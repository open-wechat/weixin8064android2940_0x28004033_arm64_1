package com.tencent.tav.core;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.tav.asset.MetadataItem;
import com.tencent.tav.core.parallel.info.PipelineIndicatorInfo;
import com.tencent.tav.coremedia.CMPerformance;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.EncoderWriter;
import com.tencent.tav.decoder.Filter;
import com.tencent.tav.decoder.LookUpFilter;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.decoder.ofs.OESTextureBlitter;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes13.dex */
public class AssetWriterInput {
    private IAssetWriter assetWriter;
    private Handler handler;
    private HandlerThread handlerThread;
    public PipelineIndicatorInfo indicatorInfo;
    private boolean isEnableNewTextureBlitting;
    private Bitmap lutBitmap;
    public Filter matrixFilter;
    private int mediaType;
    private List<MetadataItem> metadata;
    public TextureInfo oesTextureBlitTexture;
    public OESTextureBlitter oesTextureBlitter;
    private WriterProgressListener progressListener;
    private boolean readyForMoreMediaData;
    private StatusListener statusListener;
    private Matrix transform;
    private EncoderWriter writer;
    private Handler writerHandler;
    private HandlerThread writerThread;
    private final String TAG = "AssetWriterInput" + hashCode();
    private final float[] surfaceTextureRotateBackTransform = new float[16];
    private boolean started = false;
    private boolean stop = false;
    private long renderCost = 0;

    /* renamed from: com.tencent.tav.core.AssetWriterInput$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Runnable val$callback;

        public AnonymousClass1(Runnable runnable) {
            runnable = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AssetWriterInput.this.start()) {
                runnable.run();
            }
        }
    }

    /* renamed from: com.tencent.tav.core.AssetWriterInput$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Runnable val$callback;

        public AnonymousClass2(Runnable runnable) {
            runnable = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AssetWriterInput.this.start()) {
                runnable.run();
            }
        }
    }

    /* renamed from: com.tencent.tav.core.AssetWriterInput$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AssetWriterInput.this.mediaType == 1) {
                try {
                    AssetWriterInput.this.writer.endWriteVideoSample(null);
                } catch (Throwable th6) {
                    if (AssetWriterInput.this.progressListener != null) {
                        AssetWriterInput.this.progressListener.onError(new ExportErrorStatus(-123, th6, "", AssetWriterInput.this.indicatorInfo));
                        return;
                    }
                }
                if (AssetWriterInput.this.progressListener != null) {
                    AssetWriterInput.this.progressListener.onProgressChanged(AssetWriterInput.this, -1L);
                    return;
                }
                return;
            }
            try {
                AssetWriterInput.this.writer.endWriteAudioSample();
            } catch (Throwable th7) {
                if (AssetWriterInput.this.progressListener != null) {
                    AssetWriterInput.this.progressListener.onError(new ExportErrorStatus(-124, th7, "", AssetWriterInput.this.indicatorInfo));
                    return;
                }
            }
            if (AssetWriterInput.this.progressListener != null) {
                AssetWriterInput.this.progressListener.onProgressChanged(AssetWriterInput.this, -1L);
            }
        }
    }

    public interface StatusListener {
        void statusChanged(AssetWriterInput assetWriterInput, AssetWriterStatus assetWriterStatus);
    }

    public class WriterAudioRunnable implements Runnable {
        private final boolean isEndBuffer;
        private final CMSampleBuffer sampleBuffer;

        public /* synthetic */ WriterAudioRunnable(AssetWriterInput assetWriterInput, CMSampleBuffer cMSampleBuffer, boolean z16, AnonymousClass1 anonymousClass1) {
            this(cMSampleBuffer, z16);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AssetWriterInput.this.handler == null || AssetWriterInput.this.writer.isReleased()) {
                return;
            }
            long audioPresentationTimeUs = -1;
            try {
                if (this.isEndBuffer) {
                    AssetWriterInput.this.writer.endWriteAudioSample();
                } else {
                    AssetWriterInput.this.writer.writeAudioSample(this.sampleBuffer.getTime().getTimeUs(), this.sampleBuffer.getSampleByteBuffer());
                    audioPresentationTimeUs = AssetWriterInput.this.writer.getAudioPresentationTimeUs();
                }
            } catch (Throwable th6) {
                ExportErrorStatus errorStatus = th6 instanceof ExportRuntimeException ? th6.getErrorStatus() : new ExportErrorStatus(-122, th6);
                if (AssetWriterInput.this.progressListener != null) {
                    AssetWriterInput assetWriterInput = AssetWriterInput.this;
                    errorStatus.indicatorInfo = assetWriterInput.indicatorInfo;
                    assetWriterInput.progressListener.onError(errorStatus);
                    return;
                }
            }
            if (AssetWriterInput.this.progressListener != null) {
                AssetWriterInput.this.progressListener.onProgressChanged(AssetWriterInput.this, audioPresentationTimeUs);
            }
        }

        private WriterAudioRunnable(CMSampleBuffer cMSampleBuffer, boolean z16) {
            this.sampleBuffer = cMSampleBuffer;
            this.isEndBuffer = z16;
        }
    }

    public interface WriterProgressListener {
        void onError(ExportErrorStatus exportErrorStatus);

        void onProgressChanged(AssetWriterInput assetWriterInput, long j16);
    }

    public class WriterVideoRunnable implements Runnable {
        private final CMSampleBuffer sampleBuffer;

        public /* synthetic */ WriterVideoRunnable(AssetWriterInput assetWriterInput, CMSampleBuffer cMSampleBuffer, AnonymousClass1 anonymousClass1) {
            this(cMSampleBuffer);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AssetWriterInput.this.handler != null) {
                try {
                    AssetWriterInput.this.writer.writeVideoSample(this.sampleBuffer);
                    CMSampleBuffer cMSampleBuffer = this.sampleBuffer;
                    if (cMSampleBuffer != null && cMSampleBuffer.getState().stateMatchingTo(-1)) {
                        AssetWriterInput.this.writer.endWriteVideoSample(this.sampleBuffer);
                    }
                } catch (Throwable th6) {
                    ExportErrorStatus errorStatus = th6 instanceof ExportRuntimeException ? th6.getErrorStatus() : new ExportErrorStatus(-121, th6);
                    if (AssetWriterInput.this.progressListener != null) {
                        AssetWriterInput assetWriterInput = AssetWriterInput.this;
                        errorStatus.indicatorInfo = assetWriterInput.indicatorInfo;
                        assetWriterInput.progressListener.onError(errorStatus);
                        return;
                    }
                }
                if (AssetWriterInput.this.progressListener != null) {
                    WriterProgressListener writerProgressListener = AssetWriterInput.this.progressListener;
                    AssetWriterInput assetWriterInput2 = AssetWriterInput.this;
                    writerProgressListener.onProgressChanged(assetWriterInput2, assetWriterInput2.writer.getVideoPresentationTimeUs());
                }
            }
        }

        private WriterVideoRunnable(CMSampleBuffer cMSampleBuffer) {
            this.sampleBuffer = cMSampleBuffer;
        }
    }

    public AssetWriterInput(int i16, boolean z16) {
        this.mediaType = i16;
        this.isEnableNewTextureBlitting = z16;
    }

    private ExportErrorStatus appendAudioSampleBuffer(CMSampleBuffer cMSampleBuffer) {
        boolean zSmallThan = cMSampleBuffer.getTime().smallThan(CMTime.CMTimeZero);
        if (!zSmallThan) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(cMSampleBuffer.getSampleByteBuffer().limit());
            byteBufferAllocate.order(cMSampleBuffer.getSampleByteBuffer().order());
            byteBufferAllocate.put(cMSampleBuffer.getSampleByteBuffer());
            byteBufferAllocate.flip();
            cMSampleBuffer = new CMSampleBuffer(cMSampleBuffer.getTime(), byteBufferAllocate);
        }
        this.writerHandler.post(new WriterAudioRunnable(cMSampleBuffer, zSmallThan));
        return null;
    }

    private ExportErrorStatus appendVideoSampleBuffer(CMSampleBuffer cMSampleBuffer) {
        return appendVideoSampleBuffer(cMSampleBuffer, false);
    }

    private static float[] calculateFillingMVP(TextureInfo textureInfo, int i16, int i17) {
        int iWidth;
        int iHeight;
        float f16;
        float f17;
        if (textureInfo.getTextureRect() != null) {
            iWidth = textureInfo.getTextureRect().width();
            iHeight = textureInfo.getTextureRect().height();
        } else {
            iWidth = textureInfo.width;
            iHeight = textureInfo.height;
        }
        if (textureInfo.getSurfaceTextureRotation() % 180 != 0) {
            int i18 = iHeight;
            iHeight = iWidth;
            iWidth = i18;
        }
        float f18 = i16 / i17;
        float f19 = iWidth / iHeight;
        if (f18 > f19) {
            f17 = f18 / f19;
            f16 = 1.0f;
        } else {
            f16 = f19 / f18;
            f17 = 1.0f;
        }
        float[] fArr = new float[16];
        android.opengl.Matrix.setIdentityM(fArr, 0);
        android.opengl.Matrix.scaleM(fArr, 0, f16, f17, 1.0f);
        return fArr;
    }

    private TextureInfo createBlitTexture(int i16, int i17) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i18 = iArr[0];
        GLES20.glBindTexture(3553, i18);
        RenderContext.checkEglError("glBindTexture mTextureID");
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        RenderContext.checkEglError("glTexParameter");
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGB, i16, i17, 0, NativeBitmapStruct.GLFormat.GL_RGB, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        return new TextureInfo(i18, 3553, i16, i17, null, 0);
    }

    private void onStartError(Exception exc, int i16) {
        ExportErrorStatus exportErrorStatus;
        if (exc instanceof ExportRuntimeException) {
            exportErrorStatus = ((ExportRuntimeException) exc).getErrorStatus();
        } else {
            exportErrorStatus = new ExportErrorStatus(i16 == 1 ? -101 : -102, exc);
        }
        WriterProgressListener writerProgressListener = this.progressListener;
        if (writerProgressListener != null) {
            exportErrorStatus.indicatorInfo = this.indicatorInfo;
            writerProgressListener.onError(exportErrorStatus);
        }
    }

    private TextureInfo renderSampleBuffer(CMSampleBuffer cMSampleBuffer) {
        TextureInfo textureInfo = cMSampleBuffer.getTextureInfo();
        if (textureInfo == null) {
            return null;
        }
        boolean z16 = !this.writer.isVideoEncodeNeedVideoRenderOutputTexture();
        if (!this.isEnableNewTextureBlitting || textureInfo.getSurfaceTextureTransform() == null) {
            if (this.matrixFilter == null) {
                Bitmap bitmap = this.lutBitmap;
                if (bitmap == null || bitmap.isRecycled()) {
                    this.matrixFilter = new Filter();
                } else {
                    this.matrixFilter = new LookUpFilter(this.lutBitmap);
                }
                this.matrixFilter.setRendererWidth(this.assetWriter.renderContext().width());
                this.matrixFilter.setRendererHeight(this.assetWriter.renderContext().height());
                this.matrixFilter.setRenderForScreen(z16);
            }
            return this.matrixFilter.applyFilter(textureInfo, this.transform, textureInfo.getTextureMatrix());
        }
        if (this.oesTextureBlitter == null) {
            OESTextureBlitter oESTextureBlitter = new OESTextureBlitter();
            this.oesTextureBlitter = oESTextureBlitter;
            oESTextureBlitter.setLut(this.lutBitmap);
            int iWidth = this.assetWriter.renderContext().width();
            int iHeight = this.assetWriter.renderContext().height();
            this.oesTextureBlitter.setMVPMatrix(calculateFillingMVP(textureInfo, iWidth, iHeight));
            this.oesTextureBlitTexture = createBlitTexture(iWidth, iHeight);
        }
        OESTextureBlitter oESTextureBlitter2 = this.oesTextureBlitter;
        float[] surfaceTextureTransform = textureInfo.getSurfaceTextureTransform();
        int i16 = z16 ? -1 : this.oesTextureBlitTexture.textureID;
        TextureInfo textureInfo2 = this.oesTextureBlitTexture;
        oESTextureBlitter2.blitTo(textureInfo, surfaceTextureTransform, i16, textureInfo2.width, textureInfo2.height);
        if (z16) {
            return null;
        }
        return this.oesTextureBlitTexture;
    }

    public void addStatusListener(StatusListener statusListener) {
        this.statusListener = statusListener;
    }

    public ExportErrorStatus appendSampleBuffer(CMSampleBuffer cMSampleBuffer) {
        return appendSampleBuffer(cMSampleBuffer, false);
    }

    public synchronized void close() {
        Logger.i(this.TAG, "close");
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread != null) {
            this.readyForMoreMediaData = false;
            handlerThread.quit();
            this.handlerThread = null;
            this.handler = null;
        }
        if (this.writerThread != null) {
            this.writerHandler.removeCallbacks(null);
            this.writerThread.quit();
            this.writerThread = null;
            this.writerHandler = null;
        }
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public List<MetadataItem> getMetadata() {
        return this.metadata;
    }

    public void initConfig(IAssetWriter iAssetWriter) {
        this.assetWriter = iAssetWriter;
        this.writer = iAssetWriter.encoderWriter();
    }

    public boolean isReadyForMoreMediaData() {
        if (this.readyForMoreMediaData) {
            if (this.mediaType == 1) {
                if (this.writer.videoTrackWritable()) {
                    return true;
                }
            } else if (this.writer.audioTrackWritable()) {
                return true;
            }
        }
        return false;
    }

    public void markAsFinished() {
        this.writerHandler.post(new Runnable() { // from class: com.tencent.tav.core.AssetWriterInput.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AssetWriterInput.this.mediaType == 1) {
                    try {
                        AssetWriterInput.this.writer.endWriteVideoSample(null);
                    } catch (Throwable th6) {
                        if (AssetWriterInput.this.progressListener != null) {
                            AssetWriterInput.this.progressListener.onError(new ExportErrorStatus(-123, th6, "", AssetWriterInput.this.indicatorInfo));
                            return;
                        }
                    }
                    if (AssetWriterInput.this.progressListener != null) {
                        AssetWriterInput.this.progressListener.onProgressChanged(AssetWriterInput.this, -1L);
                        return;
                    }
                    return;
                }
                try {
                    AssetWriterInput.this.writer.endWriteAudioSample();
                } catch (Throwable th7) {
                    if (AssetWriterInput.this.progressListener != null) {
                        AssetWriterInput.this.progressListener.onError(new ExportErrorStatus(-124, th7, "", AssetWriterInput.this.indicatorInfo));
                        return;
                    }
                }
                if (AssetWriterInput.this.progressListener != null) {
                    AssetWriterInput.this.progressListener.onProgressChanged(AssetWriterInput.this, -1L);
                }
            }
        });
    }

    public void postRunnable(Runnable runnable) {
        if (this.handler == null || !this.handlerThread.isAlive()) {
            return;
        }
        this.handler.post(runnable);
    }

    public synchronized void requestMediaDataWhenReadyOnQueue(HandlerThread handlerThread, Runnable runnable) {
        if (this.handler != null) {
            Logger.e(this.TAG, "\u6b63\u5728\u5904\u7406\u4e0a\u4e00\u6b21\u7684request\u8bf7\u6c42\uff0c\u65e0\u6cd5\u91cd\u590d\u53d1\u8d77");
            return;
        }
        if (this.assetWriter == null) {
            Logger.e(this.TAG, "\u8fd8\u6ca1\u6709\u4e0eAssetWriter\u5173\u8054\uff0c\u65e0\u6cd5\u53d1\u8d77request\u8bf7\u6c42");
            return;
        }
        this.handlerThread = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.handler = handler;
        handler.post(new Runnable() { // from class: com.tencent.tav.core.AssetWriterInput.2
            final /* synthetic */ Runnable val$callback;

            public AnonymousClass2(Runnable runnable2) {
                runnable = runnable2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AssetWriterInput.this.start()) {
                    runnable.run();
                }
            }
        });
        HandlerThread handlerThread2 = new HandlerThread("writerThread");
        this.writerThread = handlerThread2;
        handlerThread2.start();
        this.writerHandler = new Handler(this.writerThread.getLooper());
    }

    public void reset(Runnable runnable) {
        this.handler.post(new Runnable() { // from class: com.tencent.tav.core.AssetWriterInput.1
            final /* synthetic */ Runnable val$callback;

            public AnonymousClass1(Runnable runnable2) {
                runnable = runnable2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AssetWriterInput.this.start()) {
                    runnable.run();
                }
            }
        });
    }

    public void setEnableLut(Bitmap bitmap) {
        this.lutBitmap = bitmap;
    }

    public void setMetadata(List<MetadataItem> list) {
        this.metadata = list;
    }

    public void setTransform(Matrix matrix) {
        this.transform = matrix;
    }

    public void setWriterProgressListener(WriterProgressListener writerProgressListener) {
        this.progressListener = writerProgressListener;
    }

    public boolean start() {
        Logger.i(this.TAG, "start");
        if (this.started) {
            return true;
        }
        try {
            if (this.mediaType == 1) {
                this.writer.startVideoEncoder();
                this.writer.setVideoSampleRenderContext(this.assetWriter.renderContext());
            } else {
                this.writer.startAudioEncoder();
            }
            this.readyForMoreMediaData = true;
            this.started = true;
        } catch (Exception e16) {
            Logger.e(this.TAG, "start: ", e16);
            onStartError(e16, this.mediaType);
        }
        return this.started;
    }

    public void stop() {
        this.stop = true;
        this.readyForMoreMediaData = false;
    }

    private ExportErrorStatus appendVideoSampleBuffer(CMSampleBuffer cMSampleBuffer, boolean z16) {
        ExportErrorStatus exportErrorStatus;
        CMPerformance cMPerformance = new CMPerformance(CMPerformance.CMPerformanceStage.ENCODE_RENDER_CLEAR);
        cMPerformance.markStart();
        try {
            this.assetWriter.renderContext().makeCurrent(z16);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16640);
            cMPerformance.markEnd();
            if (cMSampleBuffer == null || cMSampleBuffer.getTime().getTimeUs() < 0) {
                exportErrorStatus = null;
            } else {
                Logger.i(this.TAG, "appendSampleBuffer: start " + cMSampleBuffer.getTime());
                CMPerformance cMPerformance2 = new CMPerformance(CMPerformance.CMPerformanceStage.ENCODE_RENDER);
                cMPerformance2.addPreNode(cMPerformance);
                cMPerformance2.markStart();
                try {
                    TextureInfo textureInfoRenderSampleBuffer = renderSampleBuffer(cMSampleBuffer);
                    if (this.writer.isVideoEncodeNeedVideoRenderOutputTexture()) {
                        GLES20.glFinish();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.writer.processVideoTexture(textureInfoRenderSampleBuffer, cMSampleBuffer.getTime());
                    this.renderCost += System.currentTimeMillis() - jCurrentTimeMillis;
                    exportErrorStatus = null;
                } catch (Exception e16) {
                    exportErrorStatus = new ExportErrorStatus(-112, e16);
                }
                cMPerformance2.markEnd();
                CMPerformance cMPerformance3 = new CMPerformance(CMPerformance.CMPerformanceStage.ENCODE_SWAP_BUFFER);
                cMPerformance3.addPreNode(cMPerformance2);
                cMPerformance3.markStart();
                try {
                    this.assetWriter.renderContext().setPresentationTime(cMSampleBuffer.getTime().getTimeUs());
                    this.assetWriter.renderContext().swapBuffers();
                } catch (Exception e17) {
                    exportErrorStatus = new ExportErrorStatus(-113, e17);
                }
                cMPerformance3.markEnd();
                cMSampleBuffer.getState().performance = cMPerformance3;
                Logger.v(this.TAG, "appendSampleBuffer: end " + cMSampleBuffer.getTime());
            }
            this.writerHandler.post(new WriterVideoRunnable(cMSampleBuffer));
            return exportErrorStatus;
        } catch (Exception e18) {
            return new ExportErrorStatus(-111, e18);
        }
    }

    public ExportErrorStatus appendSampleBuffer(CMSampleBuffer cMSampleBuffer, boolean z16) {
        if (!this.stop) {
            try {
                Logger.i(this.TAG, "appendSampleBuffer: start " + cMSampleBuffer.getTime() + " type: " + this.mediaType);
                if (this.mediaType == 1 && this.assetWriter.renderContext() != null) {
                    return appendVideoSampleBuffer(cMSampleBuffer, z16);
                }
                if (this.mediaType == 2) {
                    return appendAudioSampleBuffer(cMSampleBuffer);
                }
            } catch (Throwable th6) {
                Logger.e(this.TAG, "appendSampleBuffer: error", th6);
                StatusListener statusListener = this.statusListener;
                if (statusListener != null) {
                    statusListener.statusChanged(this, AssetWriterStatus.AssetWriterStatusFailed);
                }
                return new ExportErrorStatus(-110, th6);
            }
        }
        return new ExportErrorStatus(-11);
    }
}

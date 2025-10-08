package com.tencent.tav.core;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.tav.asset.Asset;
import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.core.compositing.VideoCompositing;
import com.tencent.tav.core.composition.VideoComposition;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.Filter;
import com.tencent.tav.decoder.LookUpFilter;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.RenderContextParams;
import com.tencent.tav.decoder.logger.Logger;
import ie0.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;

/* loaded from: classes13.dex */
public class AssetImageGenerator {
    private final String TAG;
    private byte _hellAccFlag_;
    private ApertureMode apertureMode;
    private boolean appliesPreferredTrackTransform;
    protected Asset asset;
    protected AssetExtension assetExtension;
    private final ImageGeneratorThread generatorThread;
    private long generatorThreadId;
    private CGSize maximumSize;
    private ByteBuffer outBitmapReaderBuffer;
    private String outSavePath;
    private OutputBitmapFactory outputBitmapFactory;
    private RenderContext renderContext;
    private RenderContextParams renderContextParams;
    private VideoCompositing videoCompositing;
    private VideoComposition videoComposition;
    private VideoCompositionDecoderTrack videoCompositionDecoderTrack;

    /* renamed from: com.tencent.tav.core.AssetImageGenerator$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$tav$core$AssetImageGenerator$ApertureMode;

        static {
            int[] iArr = new int[ApertureMode.values().length];
            $SwitchMap$com$tencent$tav$core$AssetImageGenerator$ApertureMode = iArr;
            try {
                iArr[ApertureMode.aspectFit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$tav$core$AssetImageGenerator$ApertureMode[ApertureMode.aspectFill.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$tav$core$AssetImageGenerator$ApertureMode[ApertureMode.scaleToFit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum ApertureMode {
        aspectFit,
        aspectFill,
        scaleToFit
    }

    public enum AssetImageGeneratorResult {
        AssetImageGeneratorSucceeded,
        AssetImageGeneratorFailed,
        AssetImageGeneratorCancelled
    }

    /* loaded from: classes7.dex */
    public static class DefaultBitmapFactory implements OutputBitmapFactory {
        private byte _hellAccFlag_;

        private DefaultBitmapFactory() {
        }

        public /* synthetic */ DefaultBitmapFactory(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.tencent.tav.core.AssetImageGenerator.OutputBitmapFactory
        public Bitmap getOutputBitmap(int i16, int i17) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/tav/core/AssetImageGenerator$DefaultBitmapFactory", "getOutputBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            a.e(obj, bitmapCreateBitmap, "com/tencent/tav/core/AssetImageGenerator$DefaultBitmapFactory", "getOutputBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            return bitmapCreateBitmap;
        }
    }

    public interface ImageGeneratorListener {
        void onCompletion(CMTime cMTime, Bitmap bitmap, CMTime cMTime2, AssetImageGeneratorResult assetImageGeneratorResult);
    }

    public class ImageGeneratorThread extends HandlerThread implements Handler.Callback {
        private static final int MSG_CREATE_RENDERCONTEXT = 3;
        private static final int MSG_GENERATOR_COVER = 1;
        private static final int MSG_RELEASE = 2;
        private ImageGeneratorListener generatorListener;
        private Handler handler;
        private List<CMTime> requestedTimes;

        public ImageGeneratorThread(String str) {
            super(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void generatorCover() {
            for (CMTime cMTime : this.requestedTimes) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = cMTime;
                this.handler.sendMessage(messageObtain);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initHandler() {
            this.handler = new Handler(getLooper(), this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void release() {
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            this.handler.sendMessage(messageObtain);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            Bitmap bitmapCopyCGImageAtTimeAndActualTime;
            int i16 = message.what;
            if (i16 != 1) {
                if (i16 != 2) {
                    return false;
                }
                this.handler.removeCallbacksAndMessages(null);
                AssetImageGenerator.this.doRelease();
                quit();
                return false;
            }
            try {
                bitmapCopyCGImageAtTimeAndActualTime = AssetImageGenerator.this.copyCGImageAtTimeAndActualTime((CMTime) message.obj, null);
            } catch (Exception e16) {
                Logger.e(AssetImageGenerator.this.TAG, "copyCGImage", e16);
                bitmapCopyCGImageAtTimeAndActualTime = null;
            }
            ImageGeneratorListener imageGeneratorListener = this.generatorListener;
            if (imageGeneratorListener == null) {
                return false;
            }
            imageGeneratorListener.onCompletion((CMTime) message.obj, bitmapCopyCGImageAtTimeAndActualTime, null, bitmapCopyCGImageAtTimeAndActualTime != null ? AssetImageGeneratorResult.AssetImageGeneratorSucceeded : AssetImageGeneratorResult.AssetImageGeneratorFailed);
            return false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
        }

        public void setGeneratorListener(ImageGeneratorListener imageGeneratorListener) {
            this.generatorListener = imageGeneratorListener;
        }

        public void setRequestedTimes(List<CMTime> list) {
            this.requestedTimes = list;
        }
    }

    /* loaded from: classes7.dex */
    public interface OutputBitmapFactory {
        Bitmap getOutputBitmap(int i16, int i17);
    }

    public AssetImageGenerator(Asset asset) {
        this(asset, new AssetExtension(AssetExtension.SCENE_THUMBNAIL));
    }

    private Bitmap bitmapFromFBO(RenderContext renderContext, CMSampleBuffer cMSampleBuffer) {
        TextureInfo textureInfo = cMSampleBuffer.getTextureInfo();
        if (textureInfo == null) {
            return null;
        }
        Bitmap bitmapFromTexture = readBitmapFromTexture(renderContext, textureInfo);
        Matrix matrix = getMatrix(this.maximumSize, new CGSize(textureInfo.width, textureInfo.height));
        Matrix matrix2 = new Matrix();
        matrix2.postScale(1.0f, -1.0f);
        matrix2.postTranslate(0.0f, bitmapFromTexture.getHeight());
        if (matrix != null) {
            matrix.postConcat(matrix2);
        } else {
            matrix = matrix2;
        }
        CGSize cGSize = this.maximumSize;
        if (cGSize == null) {
            cGSize = new CGSize(textureInfo.width, textureInfo.height);
        }
        int i16 = (int) cGSize.width;
        int i17 = (int) cGSize.height;
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(i17));
        aVar.c(Integer.valueOf(i16));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmapFromTexture);
        Object obj = new Object();
        a.d(obj, aVar.b(), "com/tencent/tav/core/AssetImageGenerator", "bitmapFromFBO", "(Lcom/tencent/tav/decoder/RenderContext;Lcom/tencent/tav/coremedia/CMSampleBuffer;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        a.e(obj, bitmapCreateBitmap, "com/tencent/tav/core/AssetImageGenerator", "bitmapFromFBO", "(Lcom/tencent/tav/decoder/RenderContext;Lcom/tencent/tav/coremedia/CMSampleBuffer;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    private Bitmap doGenerator(CMTime cMTime) {
        RenderContext renderContextInitRenderContext = initRenderContext();
        CMSampleBuffer cmSampleBuffer = getCmSampleBuffer(cMTime, renderContextInitRenderContext);
        return !renderContextInitRenderContext.isPBufferEnable() ? bitmapFromFBO(renderContextInitRenderContext, cmSampleBuffer) : readBitmap(renderToMaximumSizeBox(renderContextInitRenderContext, cmSampleBuffer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRelease() {
        Logger.d(this.TAG, "doRelease: start, thread = " + Thread.currentThread().getName());
        VideoCompositionDecoderTrack videoCompositionDecoderTrack = this.videoCompositionDecoderTrack;
        if (videoCompositionDecoderTrack != null) {
            videoCompositionDecoderTrack.release();
            this.videoCompositionDecoderTrack = null;
        }
        VideoCompositing videoCompositing = this.videoCompositing;
        if (videoCompositing != null) {
            videoCompositing.release();
            this.videoCompositing = null;
        }
        RenderContext renderContext = this.renderContext;
        if (renderContext != null) {
            renderContext.release();
            this.renderContext = null;
        }
        this.videoComposition = null;
        Logger.d(this.TAG, "doRelease: end, thread = " + Thread.currentThread().getName());
    }

    private CMSampleBuffer getCmSampleBuffer(CMTime cMTime, RenderContext renderContext) {
        if (this.videoCompositionDecoderTrack == null) {
            this.videoCompositionDecoderTrack = new VideoCompositionDecoderTrack(this.assetExtension, 1);
            for (AssetTrack assetTrack : this.asset.getTracks()) {
                if (assetTrack.getMediaType() == 1) {
                    this.videoCompositionDecoderTrack.addTrack(assetTrack);
                }
            }
            this.videoCompositionDecoderTrack.setVideoComposition(this.videoComposition);
            VideoComposition videoComposition = this.videoComposition;
            VideoCompositing customVideoCompositor = videoComposition == null ? null : videoComposition.getCustomVideoCompositor();
            this.videoCompositing = customVideoCompositor;
            this.videoCompositionDecoderTrack.setVideoCompositing(customVideoCompositor);
            this.videoCompositionDecoderTrack.start(renderContext);
        }
        this.videoCompositionDecoderTrack.seekTo(cMTime, false, true);
        return this.videoCompositionDecoderTrack.readSample(cMTime);
    }

    private Matrix getMatrix(CGSize cGSize, CGSize cGSize2) {
        if (cGSize == null || cGSize2 == null || this.apertureMode == null) {
            return null;
        }
        CGRect cGRect = new CGRect(new PointF(), cGSize2);
        CGRect cGRect2 = new CGRect(new PointF(), cGSize);
        int i16 = AnonymousClass1.$SwitchMap$com$tencent$tav$core$AssetImageGenerator$ApertureMode[this.apertureMode.ordinal()];
        if (i16 == 1) {
            return CGMathFunctions.transformBySourceRectFit(cGRect, cGRect2);
        }
        if (i16 == 2) {
            return CGMathFunctions.transformBySourceRectFill(cGRect, cGRect2);
        }
        if (i16 != 3) {
            return null;
        }
        return CGMathFunctions.transformByScaleFitRect(cGRect, cGRect2);
    }

    private RenderContext initRenderContext() {
        this.generatorThreadId = Thread.currentThread().getId();
        if (this.renderContext == null) {
            CGSize naturalSize = this.maximumSize;
            if (naturalSize == null) {
                naturalSize = this.asset.getNaturalSize();
            }
            RenderContext renderContext = new RenderContext((int) naturalSize.width, (int) naturalSize.height);
            this.renderContext = renderContext;
            renderContext.setParams(this.renderContextParams);
        }
        this.renderContext.makeCurrent();
        return this.renderContext;
    }

    private Bitmap readBitmap(CGSize cGSize) {
        if (this.outputBitmapFactory == null) {
            this.outputBitmapFactory = new DefaultBitmapFactory(null);
        }
        Bitmap outputBitmap = this.outputBitmapFactory.getOutputBitmap((int) cGSize.width, (int) cGSize.height);
        if (outputBitmap.getConfig() != Bitmap.Config.ARGB_8888 && outputBitmap.getConfig() != Bitmap.Config.ARGB_4444) {
            Logger.e(this.TAG, "readBitmap: bitmap \u683c\u5f0f\u9519\u8bef\uff1a\u6682\u65f6\u53ea\u652f\u6301ARGB_8888\u3001ARGB_4444\u683c\u5f0f");
            return outputBitmap;
        }
        int width = outputBitmap.getWidth() * outputBitmap.getHeight() * 4;
        ByteBuffer byteBuffer = this.outBitmapReaderBuffer;
        if (byteBuffer == null || byteBuffer.capacity() < width) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(width);
            this.outBitmapReaderBuffer = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            this.outBitmapReaderBuffer.rewind();
            this.outBitmapReaderBuffer.clear();
        }
        GLES20.glReadPixels(0, 0, outputBitmap.getWidth(), outputBitmap.getHeight(), NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.outBitmapReaderBuffer);
        this.outBitmapReaderBuffer.rewind();
        outputBitmap.copyPixelsFromBuffer(this.outBitmapReaderBuffer);
        this.outBitmapReaderBuffer.clear();
        return outputBitmap;
    }

    private Bitmap readBitmapFromTexture(RenderContext renderContext, TextureInfo textureInfo) {
        renderContext.makeCurrent();
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureInfo.textureID, 0);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(textureInfo.width * textureInfo.height * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.rewind();
        GLES20.glReadPixels(0, 0, textureInfo.width, textureInfo.height, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, byteBufferAllocateDirect);
        int i16 = textureInfo.width;
        int i17 = textureInfo.height;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/tav/core/AssetImageGenerator", "readBitmapFromTexture", "(Lcom/tencent/tav/decoder/RenderContext;Lcom/tencent/tav/coremedia/TextureInfo;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/tav/core/AssetImageGenerator", "readBitmapFromTexture", "(Lcom/tencent/tav/decoder/RenderContext;Lcom/tencent/tav/coremedia/TextureInfo;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        byteBufferAllocateDirect.rewind();
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        return bitmapCreateBitmap;
    }

    private CGSize renderToMaximumSizeBox(RenderContext renderContext, CMSampleBuffer cMSampleBuffer) {
        TextureInfo textureInfo = cMSampleBuffer.getTextureInfo();
        CGSize cGSize = this.maximumSize;
        if (cGSize == null) {
            cGSize = new CGSize(textureInfo.width, textureInfo.height);
        }
        if (textureInfo != null) {
            VideoComposition videoComposition = this.videoComposition;
            Filter lookUpFilter = videoComposition != null && videoComposition.getLutBitmap() != null && !this.videoComposition.getLutBitmap().isRecycled() ? new LookUpFilter(this.videoComposition.getLutBitmap()) : new Filter();
            lookUpFilter.setRendererWidth((int) cGSize.width);
            lookUpFilter.setRendererHeight((int) cGSize.height);
            Matrix matrix = getMatrix(this.maximumSize, new CGSize(textureInfo.width, textureInfo.height));
            renderContext.makeCurrent();
            Matrix matrix2 = new Matrix();
            matrix2.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f});
            int[] iArr = new int[4];
            GLES20.glGetIntegerv(2978, iArr, 0);
            GLES20.glViewport(0, 0, (int) cGSize.width, (int) cGSize.height);
            lookUpFilter.applyFilter(textureInfo, matrix, matrix2);
            lookUpFilter.release();
            renderContext.setPresentationTime(cMSampleBuffer.getTime().getTimeUs());
            renderContext.swapBuffers();
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        return cGSize;
    }

    public Bitmap copyCGImageAtTimeAndActualTime(CMTime cMTime, CMTime cMTime2) throws Exception {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return doGenerator(cMTime);
        }
        throw new Exception("cannot process in the main thread");
    }

    public void generateCGImagesAsynchronouslyForTimes(List<CMTime> list, ImageGeneratorListener imageGeneratorListener) {
        this.generatorThread.setRequestedTimes(list);
        this.generatorThread.setGeneratorListener(imageGeneratorListener);
        this.generatorThread.generatorCover();
    }

    public AssetExtension getAssetExtension() {
        return this.assetExtension;
    }

    public RenderContextParams getRenderContextParams() {
        return this.renderContextParams;
    }

    public void release() {
        if (Thread.currentThread().getId() != this.generatorThreadId) {
            this.generatorThread.release();
            this.videoComposition = null;
        } else {
            doRelease();
            this.generatorThread.quit();
        }
    }

    public void setApertureMode(ApertureMode apertureMode) {
        this.apertureMode = apertureMode;
    }

    public void setAppliesPreferredTrackTransform(boolean z16) {
        this.appliesPreferredTrackTransform = z16;
    }

    public void setMaximumSize(CGSize cGSize) {
        this.maximumSize = cGSize;
    }

    public void setOutSavePath(String str) {
        this.outSavePath = str;
    }

    public void setOutputBitmapFactory(OutputBitmapFactory outputBitmapFactory) {
        this.outputBitmapFactory = outputBitmapFactory;
    }

    public void setRenderContextParams(RenderContextParams renderContextParams) {
        this.renderContextParams = renderContextParams;
        RenderContext renderContext = this.renderContext;
        if (renderContext != null) {
            renderContext.setParams(renderContextParams);
        }
    }

    public void setVideoComposition(VideoComposition videoComposition) {
        this.videoComposition = videoComposition;
    }

    public AssetImageGenerator(Asset asset, AssetExtension assetExtension) {
        this.TAG = "AssetImageGenerator@" + Integer.toHexString(hashCode());
        this.generatorThreadId = -1L;
        this.asset = asset;
        this.assetExtension = assetExtension;
        this.apertureMode = ApertureMode.aspectFit;
        ImageGeneratorThread imageGeneratorThread = new ImageGeneratorThread("image_generator");
        this.generatorThread = imageGeneratorThread;
        imageGeneratorThread.start();
        imageGeneratorThread.initHandler();
    }
}

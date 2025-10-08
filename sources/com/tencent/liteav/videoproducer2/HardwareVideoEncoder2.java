package com.tencent.liteav.videoproducer2;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.k;
import com.tencent.liteav.base.util.t;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.egl.EGLCore;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.frame.d;
import com.tencent.liteav.videobase.frame.h;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.videobase.e;
import com.tencent.liteav.videoproducer.encoder.VideoEncodeParams;
import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;
import com.tencent.liteav.videoproducer.encoder.b;
import com.tencent.liteav.videoproducer.encoder.e;
import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;
import com.tencent.tavkit.component.TAVExporter;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class HardwareVideoEncoder2 {
    private EGLCore mEGLCore;
    private Surface mInputSurface;
    private long mNativeHandler;
    private final VideoEncodeParams mParams;
    private h mPixelFrameRenderer;
    private HWEncoderServerConfig mServerConfig;
    private Object mSharedContext;
    private b mSurfaceInputVideoEncoder;
    private String mTAG;
    private String mTraceId;
    private final Size mSurfaceSize = new Size(0, 0);
    private final AtomicBoolean mNeedRestart = new AtomicBoolean(false);
    private final Bundle mSessionStates = new Bundle();
    private final com.tencent.liteav.base.b.b mThrottlers = new com.tencent.liteav.base.b.b();
    private long mPreFrameTimeStamp = 0;
    private final e.a mVideoEncoderListener = new e.a() { // from class: com.tencent.liteav.videoproducer2.HardwareVideoEncoder2.1
        @Override // com.tencent.liteav.videoproducer.encoder.e.a
        public final void a() {
            HardwareVideoEncoder2.this.mNeedRestart.set(true);
        }

        @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.b
        public final void onBitrateModeUpdated(VideoEncoderDef.BitrateMode bitrateMode) {
            HardwareVideoEncoder2 hardwareVideoEncoder2 = HardwareVideoEncoder2.this;
            hardwareVideoEncoder2.nativeOnBitrateModeUpdated(hardwareVideoEncoder2.mNativeHandler, bitrateMode.mValue);
        }

        @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.b
        public final void onEncodedFail(e.a aVar) {
            e.a aVar2 = e.a.ERR_CODE_NONE;
            HardwareVideoEncoder2.this.notifyEncodeFail();
        }

        @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.b
        public final synchronized void onEncodedNAL(EncodedVideoFrame encodedVideoFrame, boolean z16) {
            if (HardwareVideoEncoder2.this.mNativeHandler == 0 || z16) {
                LiteavLog.d(HardwareVideoEncoder2.this.mTAG, "onEncodedNAL mNativeHandler=%d,isEos=%b", Long.valueOf(HardwareVideoEncoder2.this.mNativeHandler), Boolean.valueOf(z16));
                return;
            }
            HardwareVideoEncoder2 hardwareVideoEncoder2 = HardwareVideoEncoder2.this;
            long j16 = hardwareVideoEncoder2.mNativeHandler;
            ByteBuffer byteBuffer = encodedVideoFrame.data;
            int i16 = encodedVideoFrame.nalType.mValue;
            int i17 = encodedVideoFrame.profileType.mValue;
            int i18 = encodedVideoFrame.codecType.mValue;
            int i19 = encodedVideoFrame.rotation;
            long j17 = encodedVideoFrame.dts;
            long j18 = encodedVideoFrame.pts;
            long j19 = encodedVideoFrame.gopIndex;
            long j26 = encodedVideoFrame.gopFrameIndex;
            long j27 = encodedVideoFrame.frameIndex;
            long j28 = encodedVideoFrame.refFrameIndex;
            int i26 = encodedVideoFrame.width;
            int i27 = encodedVideoFrame.height;
            Integer num = encodedVideoFrame.svcInfo;
            hardwareVideoEncoder2.nativeOnEncodedNAL(j16, encodedVideoFrame, byteBuffer, i16, i17, i18, i19, j17, j18, j19, j26, j27, j28, i26, i27, num != null, num == null ? 0 : num.intValue());
        }
    };

    public HardwareVideoEncoder2(long j16, String str, VideoEncodeParams videoEncodeParams) {
        this.mTraceId = str;
        this.mTAG = str + "HardwareVideoEncoder2_" + hashCode();
        this.mNativeHandler = j16;
        this.mParams = videoEncodeParams;
    }

    public static PixelFrame createPixelFrameByTexture(int i16, int i17, int i18, int i19, long j16, int i26, boolean z16, boolean z17, int i27, Object obj) {
        int i28 = GLConstants.a.TEXTURE_2D.mValue;
        GLConstants.PixelFormatType.RGBA.getValue();
        PixelFrame pixelFrame = new PixelFrame(i16, i17, 0, i18, i19);
        pixelFrame.setMirrorHorizontal(z16);
        pixelFrame.setMirrorVertical(z17);
        pixelFrame.setTextureId(i27);
        pixelFrame.setGLContext(obj);
        pixelFrame.setRotation(k.a(i26));
        pixelFrame.setTimestamp(j16);
        return pixelFrame;
    }

    private void drawFrameToInputSurface(PixelFrame pixelFrame) {
        EGLCore eGLCore = this.mEGLCore;
        if (eGLCore == null) {
            return;
        }
        try {
            eGLCore.makeCurrent();
            PixelFrame pixelFrame2 = new PixelFrame(pixelFrame);
            boolean z16 = true;
            if (pixelFrame2.getRotation() == k.ROTATION_90 || pixelFrame2.getRotation() == k.ROTATION_270) {
                if (pixelFrame2.isMirrorHorizontal()) {
                    z16 = false;
                }
                pixelFrame2.setMirrorHorizontal(z16);
            } else {
                if (pixelFrame2.isMirrorVertical()) {
                    z16 = false;
                }
                pixelFrame2.setMirrorVertical(z16);
            }
            Size size = this.mSurfaceSize;
            OpenGlUtils.glViewport(0, 0, size.width, size.height);
            h hVar = this.mPixelFrameRenderer;
            if (hVar != null) {
                hVar.a(pixelFrame2, GLConstants.GLScaleType.CENTER_CROP, (d) null);
            }
            b bVar = this.mSurfaceInputVideoEncoder;
            long timestamp = pixelFrame2.getTimestamp();
            if (bVar.f28676i.isEmpty()) {
                bVar.f28677j.set(SystemClock.elapsedRealtime());
            }
            bVar.f28676i.addLast(Long.valueOf(timestamp));
            bVar.f28670c.sendEmptyMessageDelayed(10, 10L);
            if (pixelFrame2.getTimestamp() < this.mPreFrameTimeStamp) {
                LiteavLog.e(this.mTAG, "timestamp is not increase. pre: " + this.mPreFrameTimeStamp + ", cur: " + pixelFrame2.getTimestamp());
            }
            this.mPreFrameTimeStamp = pixelFrame2.getTimestamp();
            this.mEGLCore.setPresentationTime(TimeUnit.MILLISECONDS.toNanos(pixelFrame2.getTimestamp()));
            this.mEGLCore.swapBuffers();
        } catch (com.tencent.liteav.videobase.egl.d e16) {
            LiteavLog.e(this.mThrottlers.a("EncodeFrameError"), this.mTAG, "makeCurrent failed. error = ".concat(String.valueOf("VideoEncode: swapBuffer error, EGLCode:" + e16.mErrorCode + " message:" + e16.getMessage())), e16);
            notifyEncodeFail();
        }
    }

    public static Object getCurrentContext() {
        return OpenGlUtils.getCurrentContext();
    }

    private ServerVideoProducerConfig getServerVideoProducerConfig(HWEncoderServerConfig hWEncoderServerConfig) {
        ServerVideoProducerConfig serverVideoProducerConfig = new ServerVideoProducerConfig();
        serverVideoProducerConfig.setHardwareEncodeType(hWEncoderServerConfig.getHardwareEncodeType());
        serverVideoProducerConfig.setHardwareEncoderHighProfileEnable(hWEncoderServerConfig.getHardwareEncoderHighProfileEnable());
        serverVideoProducerConfig.setHardwareEncoderHighProfileSupport(hWEncoderServerConfig.getHardwareEncoderHighProfileSupport());
        Boolean boolIsHardwareEncoderBitrateModeCBRSupported = hWEncoderServerConfig.isHardwareEncoderBitrateModeCBRSupported();
        if (boolIsHardwareEncoderBitrateModeCBRSupported != null) {
            serverVideoProducerConfig.setHardwareEncoderBitrateModeCBRSupported(boolIsHardwareEncoderBitrateModeCBRSupported.booleanValue());
        }
        return serverVideoProducerConfig;
    }

    private boolean initOpenGLComponents(Object obj, Surface surface) {
        if (surface == null) {
            LiteavLog.w(this.mThrottlers.a("NoSurface"), this.mTAG, "init opengl: surface is null.", new Object[0]);
            return false;
        }
        LiteavLog.d(this.mThrottlers.a("initGL"), this.mTAG, "initOpenGLComponents", new Object[0]);
        EGLCore eGLCore = new EGLCore();
        this.mEGLCore = eGLCore;
        try {
            Size size = this.mSurfaceSize;
            eGLCore.initialize(obj, surface, size.width, size.height);
            this.mSharedContext = obj;
            Size size2 = this.mSurfaceSize;
            this.mPixelFrameRenderer = new h(size2.width, size2.height);
            return true;
        } catch (com.tencent.liteav.videobase.egl.d e16) {
            LiteavLog.e(this.mThrottlers.a("initGLError"), this.mTAG, "create EGLCore failed. error = ".concat(String.valueOf("VideoEncode: create EGLCore failed, EGLCode:" + e16.mErrorCode + " message:" + e16.getMessage())), e16);
            notifyStartEncodedFail();
            this.mEGLCore = null;
            return false;
        }
    }

    public static boolean isInUIThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnBitrateModeUpdated(long j16, int i16);

    private native void nativeOnEncodedFail(long j16);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnEncodedNAL(long j16, EncodedVideoFrame encodedVideoFrame, ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, long j17, long j18, long j19, long j26, long j27, long j28, int i26, int i27, boolean z16, int i28);

    private native void nativeOnStartEncodedFail(long j16);

    private boolean restart() {
        LiteavLog.d(this.mTAG, "reStart");
        stop();
        return start();
    }

    private boolean start() {
        if (this.mSurfaceInputVideoEncoder != null) {
            return this.mInputSurface != null;
        }
        LiteavLog.i(this.mTAG, "Start hw video encoder. %s", this.mParams);
        b bVar = new b(this.mSessionStates, new com.tencent.liteav.videobase.videobase.d(), this.mTraceId);
        this.mSurfaceInputVideoEncoder = bVar;
        bVar.f28670c = new CustomHandler(Looper.myLooper()) { // from class: com.tencent.liteav.videoproducer.encoder.b.1
            public AnonymousClass1(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 10) {
                    b.this.c();
                }
            }
        };
        this.mSurfaceInputVideoEncoder.a(getServerVideoProducerConfig(this.mServerConfig));
        b bVar2 = this.mSurfaceInputVideoEncoder;
        VideoEncodeParams videoEncodeParams = this.mParams;
        e.a aVar = this.mVideoEncoderListener;
        LiteavLog.d(bVar2.f28668a, "start");
        bVar2.f28672e = aVar;
        Surface surfaceA = bVar2.a(videoEncodeParams);
        LiteavLog.i(bVar2.f28668a, "startCodecInternal success");
        Size size = new Size(TAVExporter.VIDEO_EXPORT_WIDTH, 1280);
        VideoEncodeParams videoEncodeParams2 = bVar2.f28673f;
        if (videoEncodeParams2 != null) {
            size.set(videoEncodeParams2.width, videoEncodeParams2.height);
        }
        Pair pair = new Pair(surfaceA, size);
        this.mInputSurface = (Surface) pair.first;
        this.mSurfaceSize.set((Size) pair.second);
        if (this.mInputSurface != null) {
            return true;
        }
        notifyStartEncodedFail();
        return false;
    }

    private void stop() {
        uninitOpenGLComponents();
        Surface surface = this.mInputSurface;
        if (surface != null) {
            surface.release();
            this.mInputSurface = null;
        }
        b bVar = this.mSurfaceInputVideoEncoder;
        if (bVar != null) {
            LiteavLog.i(bVar.f28668a, "stop");
            bVar.b();
            bVar.a();
            this.mSurfaceInputVideoEncoder.a();
            this.mSurfaceInputVideoEncoder = null;
        }
    }

    private void uninitOpenGLComponents() {
        if (this.mEGLCore == null) {
            return;
        }
        LiteavLog.d(this.mThrottlers.a("uninitGL"), this.mTAG, "uninitOpenGLComponents", new Object[0]);
        try {
            this.mEGLCore.makeCurrent();
            h hVar = this.mPixelFrameRenderer;
            if (hVar != null) {
                hVar.a();
                this.mPixelFrameRenderer = null;
            }
        } catch (com.tencent.liteav.videobase.egl.d e16) {
            LiteavLog.e(this.mThrottlers.a("unintGLError"), this.mTAG, "makeCurrent failed.", e16);
        }
        EGLCore.destroy(this.mEGLCore);
        this.mEGLCore = null;
    }

    public void encodeFrame(PixelFrame pixelFrame) {
        if (pixelFrame == null) {
            return;
        }
        if (!this.mNeedRestart.getAndSet(false) || restart()) {
            if (this.mSurfaceInputVideoEncoder != null || start()) {
                pixelFrame.getGLContext();
                if (!CommonUtil.equals(pixelFrame.getGLContext(), this.mSharedContext)) {
                    uninitOpenGLComponents();
                }
                if (this.mEGLCore != null || initOpenGLComponents(pixelFrame.getGLContext(), this.mInputSurface)) {
                    this.mSurfaceInputVideoEncoder.c();
                    drawFrameToInputSurface(pixelFrame);
                }
            }
        }
    }

    public synchronized void notifyEncodeFail() {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnEncodedFail(j16);
        }
    }

    public synchronized void notifyStartEncodedFail() {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnStartEncodedFail(j16);
        }
    }

    public synchronized void release() {
        LiteavLog.d(this.mTAG, "release");
        this.mNativeHandler = 0L;
        stop();
    }

    public void requestKeyFrame() {
        b bVar = this.mSurfaceInputVideoEncoder;
        if (bVar != null) {
            bVar.d();
        }
    }

    public void setBitrate(int i16) {
        MediaCodec mediaCodec;
        LiteavLog.i(this.mTAG, "SetBitrate ".concat(String.valueOf(i16)));
        this.mParams.bitrate = i16;
        b bVar = this.mSurfaceInputVideoEncoder;
        if (bVar == null) {
            return;
        }
        VideoEncodeParams videoEncodeParams = bVar.f28673f;
        if (videoEncodeParams == null) {
            LiteavLog.w(bVar.f28668a, "encoder not started yet. set bitrate to " + i16 + " kbps will not take effect.");
            return;
        }
        if (videoEncodeParams.bitrate != i16) {
            LiteavLog.i(bVar.f28668a, "set bitrate to " + i16 + " kbps");
            boolean z16 = false;
            if (i16 < bVar.f28673f.bitrate) {
                if (bVar.f28669b.getBoolean("need_restart_when_down_bitrate", false)) {
                    z16 = true;
                } else {
                    bVar.a(i16);
                }
            }
            bVar.f28673f.bitrate = i16;
            if (LiteavSystemInfo.getSystemOSVersionInt() < 19 || (mediaCodec = bVar.f28671d) == null) {
                return;
            }
            if (!z16) {
                bVar.a(mediaCodec, i16);
                return;
            }
            bVar.f28670c.removeCallbacks(bVar.f28678k);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - bVar.f28674g;
            if (jElapsedRealtime >= TimeUnit.SECONDS.toMillis(2L)) {
                bVar.f28678k.run();
            } else {
                bVar.f28670c.postDelayed(bVar.f28678k, 2000 - jElapsedRealtime);
            }
        }
    }

    public void setHWEncoderServerConfig(HWEncoderServerConfig hWEncoderServerConfig) {
        this.mServerConfig = hWEncoderServerConfig;
        b bVar = this.mSurfaceInputVideoEncoder;
        if (bVar != null) {
            bVar.a(getServerVideoProducerConfig(hWEncoderServerConfig));
        }
    }

    public void signalEndOfStream() {
        final b bVar = this.mSurfaceInputVideoEncoder;
        if (bVar != null) {
            LiteavLog.i(bVar.f28668a, "signalEndOfStream");
            MediaCodec mediaCodec = bVar.f28671d;
            if (mediaCodec != null) {
                try {
                    mediaCodec.signalEndOfInputStream();
                } catch (Throwable th6) {
                    LiteavLog.e(bVar.f28668a, "signalEndOfStream failed.", th6);
                }
            }
            if (bVar.f28675h == null) {
                t tVar = new t(Looper.myLooper(), new t.a(bVar) { // from class: com.tencent.liteav.videoproducer.encoder.d

                    /* renamed from: a, reason: collision with root package name */
                    private final b f28696a;

                    {
                        this.f28696a = bVar;
                    }

                    @Override // com.tencent.liteav.base.util.t.a
                    public final void onTimeout() {
                        this.f28696a.c();
                    }
                });
                bVar.f28675h = tVar;
                tVar.a(30);
            }
        }
    }
}

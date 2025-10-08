package com.tencent.mm.plugin.vlog.model;

import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Surface;
import aw0.b2;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.AssetWriterVideoEncoder;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.muxer.IMediaMuxer;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.Semaphore;

/* loaded from: classes13.dex */
public final class w implements AssetWriterVideoEncoder {
    public volatile int A;
    public final ByteBuffer B;
    public final LinkedList C;
    public long D;
    public long E;

    /* renamed from: a, reason: collision with root package name */
    public final b2 f165680a;

    /* renamed from: b, reason: collision with root package name */
    public RenderContext f165681b;

    /* renamed from: c, reason: collision with root package name */
    public IMediaMuxer f165682c;

    /* renamed from: d, reason: collision with root package name */
    public int f165683d;

    /* renamed from: e, reason: collision with root package name */
    public int f165684e;

    /* renamed from: f, reason: collision with root package name */
    public CGSize f165685f;

    /* renamed from: g, reason: collision with root package name */
    public MediaFormat f165686g;

    /* renamed from: h, reason: collision with root package name */
    public volatile long f165687h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f165688i;

    /* renamed from: j, reason: collision with root package name */
    public ImageReader f165689j;

    /* renamed from: k, reason: collision with root package name */
    public ImageReader f165690k;

    /* renamed from: l, reason: collision with root package name */
    public Handler f165691l;

    /* renamed from: m, reason: collision with root package name */
    public final HandlerThread f165692m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f165693n;

    /* renamed from: o, reason: collision with root package name */
    public rm0.g f165694o;

    /* renamed from: p, reason: collision with root package name */
    public um0.h f165695p;

    /* renamed from: q, reason: collision with root package name */
    public final ConditionVariable f165696q;

    /* renamed from: r, reason: collision with root package name */
    public int f165697r;

    /* renamed from: s, reason: collision with root package name */
    public int f165698s;

    /* renamed from: t, reason: collision with root package name */
    public ByteBuffer f165699t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.sight.base.h f165700u;

    /* renamed from: v, reason: collision with root package name */
    public volatile boolean f165701v;

    /* renamed from: w, reason: collision with root package name */
    public final Object f165702w;

    /* renamed from: x, reason: collision with root package name */
    public final Semaphore f165703x;

    /* renamed from: y, reason: collision with root package name */
    public volatile int f165704y;

    /* renamed from: z, reason: collision with root package name */
    public volatile int f165705z;

    public w(b2 b2Var) {
        this.f165680a = b2Var;
        int i16 = wd5.i.f391268b;
        this.f165692m = wd5.f.a("finder_soft_encode_rgb2yuv_thread", -4);
        this.f165696q = new ConditionVariable();
        this.f165702w = new Object();
        this.f165703x = new Semaphore(1);
        this.B = ByteBuffer.allocate(1);
        this.C = new LinkedList();
        this.E = -1L;
    }

    public final void a() {
        if (this.f165700u == null) {
            IMediaMuxer iMediaMuxer = this.f165682c;
            if (iMediaMuxer instanceof TAVKitMuxer$SightVideoJNIMediaMuxer) {
                kotlin.jvm.internal.o.e(iMediaMuxer, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.TAVKitMuxer.SightVideoJNIMediaMuxer");
                if (((TAVKitMuxer$SightVideoJNIMediaMuxer) iMediaMuxer).getSightEncode() != null) {
                    IMediaMuxer iMediaMuxer2 = this.f165682c;
                    kotlin.jvm.internal.o.e(iMediaMuxer2, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.TAVKitMuxer.SightVideoJNIMediaMuxer");
                    this.f165700u = ((TAVKitMuxer$SightVideoJNIMediaMuxer) iMediaMuxer2).getSightEncode();
                    StringBuilder sb6 = new StringBuilder("set bufId:");
                    com.tencent.mm.plugin.sight.base.h hVar = this.f165700u;
                    sb6.append(hVar != null ? Integer.valueOf(hVar.f152663a) : null);
                    m2.j("MicroMsg.CompositionSoftwareEncoder", sb6.toString(), null);
                }
            }
        }
    }

    public final void b(ByteBuffer byteBuffer, long j16) {
        byteBuffer.position(0);
        com.tencent.mm.plugin.sight.base.h hVar = this.f165700u;
        if (hVar != null) {
            SightVideoJNI.writeYuvDataForMMSightEncode(hVar.f152663a, byteBuffer, this.f165683d, this.f165684e);
        }
        IMediaMuxer iMediaMuxer = this.f165682c;
        if (iMediaMuxer != null) {
            int videoId = iMediaMuxer.getVideoId();
            ByteBuffer byteBuffer2 = this.B;
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            bufferInfo.presentationTimeUs = this.f165687h;
            iMediaMuxer.writeSampleData(videoId, byteBuffer2, bufferInfo);
        }
        m2.j("MicroMsg.CompositionSoftwareEncoder", "writeSampleData timestamp:" + j16 + ", diff:" + (j16 - this.D), null);
        this.D = j16;
        this.A = this.A + 1;
    }

    public final void c() {
        Handler handler;
        synchronized (this.f165702w) {
            m2.j("MicroMsg.CompositionSoftwareEncoder", "finishEncode, imageReader:" + this.f165689j + ", isInputEndOfStream:" + this.f165688i, null);
            this.f165701v = true;
            ImageReader imageReader = this.f165689j;
            if (imageReader != null) {
                imageReader.close();
            }
            ImageReader imageReader2 = this.f165690k;
            if (imageReader2 != null) {
                imageReader2.close();
            }
            um0.h hVar = this.f165695p;
            if (hVar != null && (handler = this.f165691l) != null) {
                handler.post(new s(this, hVar));
            }
            com.tencent.mm.plugin.sight.base.h hVar2 = this.f165700u;
            if (hVar2 != null) {
                SightVideoJNI.finishVideoEncode(hVar2.f152663a);
            }
            this.f165700u = null;
            this.f165692m.quitSafely();
            this.f165691l = null;
            this.f165690k = null;
            this.f165695p = null;
            this.f165689j = null;
            m2.j("MicroMsg.CompositionSoftwareEncoder", "finishEncode, encodeYuvCount:" + this.A + ", writeYuvCount:" + this.f165705z + ", renderYuvCount:" + this.f165704y, null);
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public Surface createInputSurface() {
        m2.j("MicroMsg.CompositionSoftwareEncoder", "createInputSurface", null);
        ImageReader imageReader = this.f165689j;
        if (imageReader != null) {
            return imageReader.getSurface();
        }
        return null;
    }

    public final void d() {
        this.f165688i = true;
        this.f165687h = -1L;
        m2.j("MicroMsg.CompositionSoftwareEncoder", "onInputEndOfStream, renderYuvCount:" + this.f165704y + ", writeYuvCount:" + this.f165705z + ", writeRGBCount:0, rgbAvailableCount:0", null);
    }

    public final boolean e(int i16, int i17, Image.Plane plane, long j16) {
        synchronized (this.f165702w) {
            a();
            int rowStride = plane.getRowStride();
            int pixelStride = plane.getPixelStride();
            long j17 = j16 / 1000;
            if (this.f165699t == null) {
                this.f165699t = ByteBuffer.allocateDirect(this.f165697r * this.f165698s * pixelStride);
            }
            ByteBuffer byteBuffer = this.f165699t;
            if (byteBuffer != null) {
                byteBuffer.position(0);
            }
            ByteBuffer buffer = plane.getBuffer();
            buffer.position(0);
            ByteBuffer byteBuffer2 = this.f165699t;
            int i18 = this.f165697r;
            SightVideoJNI.nativeBufferCopy(buffer, byteBuffer2, i18 * pixelStride, this.f165698s, rowStride - (i18 * pixelStride));
            if (this.f165700u == null) {
                m2.j("MicroMsg.CompositionSoftwareEncoder", "bufId not ready, save to pending list, yuvWidth:" + this.f165697r + ", yuvHeight:" + this.f165698s + ", pixelStride:" + pixelStride, null);
                ByteBuffer byteBuffer3 = this.f165699t;
                if (byteBuffer3 == null) {
                    return false;
                }
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f165697r * this.f165698s * pixelStride);
                byteBufferAllocateDirect.put(byteBuffer3);
                this.C.add(new r(byteBufferAllocateDirect, j17));
                return false;
            }
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            m2.j("MicroMsg.CompositionSoftwareEncoder", "processImageYUVBufferToWriteYUVData, width:" + i16 + ", height:" + i17 + ", videoWidth:" + this.f165683d + ", videoHeight:" + this.f165684e, null);
            if (!this.C.isEmpty()) {
                do {
                    r rVar = (r) this.C.removeFirst();
                    b(rVar.f165644a, rVar.f165645b);
                } while (!this.C.isEmpty());
            }
            ByteBuffer byteBuffer4 = this.f165699t;
            if (byteBuffer4 != null) {
                b(byteBuffer4, j17);
            }
            m2.j("MicroMsg.CompositionSoftwareEncoder", "end processImageYUVBufferToWriteYUVData, cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            return true;
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void flush() {
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public MediaFormat getEncodeFormat() {
        MediaFormat mediaFormat = this.f165686g;
        kotlin.jvm.internal.o.d(mediaFormat);
        return mediaFormat;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public long getEncodePresentationTimeUs() {
        return this.f165687h;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public CGSize getEncodeSize() {
        CGSize cGSize = this.f165685f;
        if (cGSize != null) {
            return cGSize;
        }
        CGSize CGSizeZero = CGSize.CGSizeZero;
        kotlin.jvm.internal.o.f(CGSizeZero, "CGSizeZero");
        return CGSizeZero;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean isEncodeToEndOfStream() {
        return this.f165688i;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean isNeedVideoOutputTexture() {
        return true;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean prepare(ExportConfig exportConfig, MediaFormat mediaFormat) {
        m2.j("MicroMsg.CompositionSoftwareEncoder", "prepare, outputConfig:" + exportConfig + ", videoFormat:" + mediaFormat, null);
        if (exportConfig == null) {
            return false;
        }
        this.f165683d = exportConfig.getOutputWidth();
        this.f165684e = exportConfig.getOutputHeight();
        exportConfig.getVideoFrameRate();
        exportConfig.getVideoBitRate();
        this.f165685f = new CGSize(this.f165683d, this.f165684e);
        this.f165686g = mediaFormat;
        this.f165689j = ImageReader.newInstance(this.f165683d, this.f165684e, 1, 1);
        return true;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void processVideoTexture(TextureInfo textureInfo, CMTime sampleTime) throws Exception {
        kotlin.jvm.internal.o.g(sampleTime, "sampleTime");
        if (!this.f165693n) {
            m2.e("MicroMsg.CompositionSoftwareEncoder", "processVideoTexture imageReader not init now", null);
            throw new Exception("ImageReader not init");
        }
        this.f165703x.acquire();
        this.f165687h = sampleTime.getTimeUs();
        m2.j("MicroMsg.CompositionSoftwareEncoder", "processVideoTexture sampleTime:" + this.f165687h + ", diff:" + (this.f165687h - this.E), null);
        this.E = this.f165687h;
        if (textureInfo == null) {
            StringBuilder sb6 = new StringBuilder("muxer stared ");
            IMediaMuxer iMediaMuxer = this.f165682c;
            sb6.append(iMediaMuxer != null ? Boolean.valueOf(iMediaMuxer.getIsStarted()) : null);
            sb6.append("; texture:");
            sb6.append(textureInfo);
            m2.s("MicroMsg.CompositionSoftwareEncoder", sb6.toString(), null);
            return;
        }
        m2.j("MicroMsg.CompositionSoftwareEncoder", "input sample buffer render texture:" + textureInfo + ", sampleTime:" + sampleTime.getTimeUs(), null);
        rm0.g gVar = this.f165694o;
        if (gVar != null) {
            gVar.U = textureInfo.textureID;
        }
        if (gVar != null) {
            gVar.w(textureInfo.width, textureInfo.height);
        }
        if (this.f165695p == null) {
            m2.j("MicroMsg.CompositionSoftwareEncoder", "processVideoTexture not init rgb2yuvEGLEnvironment, sampleTime:" + this.f165687h, null);
            return;
        }
        long j16 = this.f165687h;
        Handler handler = this.f165691l;
        if (handler != null) {
            handler.post(new v(this, j16));
        }
        if (this.f165701v) {
            return;
        }
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.CompositionSoftwareEncoder", "wait output yuv data cost:" + (SystemClock.elapsedRealtime() - SystemClock.elapsedRealtime()), null);
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void release() {
        m2.j("MicroMsg.CompositionSoftwareEncoder", "release", null);
        c();
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void reset() {
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void setMediaMuxer(IMediaMuxer iMediaMuxer) {
        this.f165682c = iMediaMuxer;
        m2.j("MicroMsg.CompositionSoftwareEncoder", "setMediaMuxer: " + iMediaMuxer, null);
        if (iMediaMuxer instanceof TAVKitMuxer$SightVideoJNIMediaMuxer) {
            TAVKitMuxer$SightVideoJNIMediaMuxer tAVKitMuxer$SightVideoJNIMediaMuxer = (TAVKitMuxer$SightVideoJNIMediaMuxer) iMediaMuxer;
            tAVKitMuxer$SightVideoJNIMediaMuxer.configMuxerToSoftEncode(true);
            tAVKitMuxer$SightVideoJNIMediaMuxer.setSoftEncoder(this);
            tAVKitMuxer$SightVideoJNIMediaMuxer.configSoftEncodeCustom(this.f165680a);
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void setVideoSampleRenderContext(RenderContext renderContext) {
        this.f165681b = renderContext;
        if (renderContext == null || this.f165695p != null) {
            return;
        }
        int i16 = this.f165683d;
        int i17 = this.f165684e;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i18 = i16 / 4;
        this.f165697r = i18;
        int i19 = (i17 * 3) / 2;
        this.f165698s = i19;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i18, i19, 1, 1);
        this.f165690k = imageReaderNewInstance;
        if (imageReaderNewInstance != null) {
            HandlerThread handlerThread = this.f165692m;
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.f165691l = handler;
            imageReaderNewInstance.setOnImageAvailableListener(new t(this), handler);
            Handler handler2 = this.f165691l;
            if (handler2 != null) {
                handler2.post(new u(imageReaderNewInstance, this));
            }
        }
        this.f165696q.block(1000L);
        m2.j("MicroMsg.CompositionSoftwareEncoder", "initRgb2YuvImageReader, yuv size:[" + this.f165697r + 'x' + this.f165698s + "], cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void signalEndOfInputStream() {
        m2.j("MicroMsg.CompositionSoftwareEncoder", "signalEndOfInputStream", null);
        d();
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean start() {
        m2.j("MicroMsg.CompositionSoftwareEncoder", "start", null);
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        return true;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void stop() {
        m2.j("MicroMsg.CompositionSoftwareEncoder", "stop", null);
        c();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0022  */
    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean writeVideoSample(com.tencent.tav.coremedia.CMSampleBuffer r7, boolean r8) {
        /*
            r6 = this;
            com.tencent.tav.decoder.muxer.IMediaMuxer r0 = r6.f165682c
            r1 = -1
            if (r0 == 0) goto La
            int r0 = r0.getVideoId()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 1
            if (r0 != r1) goto Lf
            return r2
        Lf:
            r0 = 0
            if (r7 == 0) goto L22
            com.tencent.tav.decoder.muxer.IMediaMuxer r1 = r6.f165682c
            if (r1 == 0) goto L1e
            boolean r1 = r1.getIsStarted()
            if (r1 != r2) goto L1e
            r1 = r2
            goto L1f
        L1e:
            r1 = r0
        L1f:
            if (r1 == 0) goto L22
            goto L23
        L22:
            r2 = r0
        L23:
            r0 = 0
            java.lang.String r1 = "MicroMsg.CompositionSoftwareEncoder"
            if (r7 == 0) goto L4e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "writeVideoSample sampleTimeUs:"
            r3.<init>(r4)
            com.tencent.tav.coremedia.CMTime r4 = r7.getTime()
            long r4 = r4.getTimeUs()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r0)
            um0.h r3 = r6.f165695p
            if (r3 == 0) goto L4e
            boolean r3 = r6.f165688i
            if (r3 == 0) goto L4e
            r3 = -1
            r6.f165687h = r3
        L4e:
            if (r8 == 0) goto L65
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r3 = "writeVideoSample endOfStream, sampleBuffer:"
            r8.<init>(r3)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r0)
            r6.d()
        L65:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.model.w.writeVideoSample(com.tencent.tav.coremedia.CMSampleBuffer, boolean):boolean");
    }
}

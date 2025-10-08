package jm0;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.concurrent.Semaphore;

/* loaded from: classes13.dex */
public final class w {

    /* renamed from: a */
    public final com.tencent.mm.plugin.sight.base.h f281015a;

    /* renamed from: b */
    public final int f281016b;

    /* renamed from: c */
    public final int f281017c;

    /* renamed from: d */
    public ByteBuffer f281018d;

    /* renamed from: e */
    public ImageReader f281019e;

    /* renamed from: f */
    public Handler f281020f;

    /* renamed from: g */
    public final HandlerThread f281021g;

    /* renamed from: h */
    public rm0.g f281022h;

    /* renamed from: i */
    public um0.h f281023i;

    /* renamed from: j */
    public int f281024j;

    /* renamed from: k */
    public int f281025k;

    /* renamed from: l */
    public volatile boolean f281026l;

    /* renamed from: m */
    public final Object f281027m;

    /* renamed from: n */
    public volatile int f281028n;

    /* renamed from: o */
    public volatile int f281029o;

    /* renamed from: p */
    public final Semaphore f281030p;

    public w(com.tencent.mm.plugin.sight.base.h hVar, int i16, int i17) {
        this.f281015a = hVar;
        this.f281016b = i16;
        this.f281017c = i17;
        int i18 = wd5.i.f391268b;
        this.f281021g = wd5.f.a("X264TransImageReaderEncoder_rgb2yuv_thread", -4);
        this.f281027m = new Object();
        this.f281030p = new Semaphore(1);
        m2.j("MicroMsg.X264TransImageReaderEncoder", "create X264TransImageReaderEncoder, width:" + i16 + ", height:" + i17, null);
        SightVideoJNI.setI420Format(hVar != null ? hVar.f152663a : -1, true);
    }

    public static final boolean a(w wVar, int i16, int i17, Image.Plane plane) {
        synchronized (wVar.f281027m) {
            com.tencent.mm.plugin.sight.base.h hVar = wVar.f281015a;
            if (hVar != null) {
                if (hVar.f152663a >= 0) {
                    boolean z16 = x8.f182599a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    m2.j("MicroMsg.X264TransImageReaderEncoder", "processImageYUVBufferToWriteYUVData, width:" + i16 + ", height:" + i17 + ", videoWidth:" + wVar.f281016b + ", videoHeight:" + wVar.f281017c, null);
                    int rowStride = plane.getRowStride();
                    int pixelStride = plane.getPixelStride();
                    if (wVar.f281018d == null) {
                        wVar.f281018d = ByteBuffer.allocateDirect(wVar.f281024j * wVar.f281025k * pixelStride);
                    }
                    ByteBuffer byteBuffer = wVar.f281018d;
                    if (byteBuffer != null) {
                        byteBuffer.position(0);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.position(0);
                    ByteBuffer byteBuffer2 = wVar.f281018d;
                    int i18 = wVar.f281024j * pixelStride;
                    SightVideoJNI.nativeBufferCopy(buffer, byteBuffer2, i18, wVar.f281025k, rowStride - i18);
                    SightVideoJNI.writeYuvDataForMMSightEncode(wVar.f281015a.f152663a, wVar.f281018d, wVar.f281016b, wVar.f281017c);
                    m2.j("MicroMsg.X264TransImageReaderEncoder", "end processImageYUVBufferToWriteYUVData, cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                }
            }
        }
        return false;
    }

    public final void b(long j16) throws InterruptedException {
        m2.j("MicroMsg.X264TransImageReaderEncoder", "requestEncode:" + j16, null);
        Handler handler = this.f281020f;
        if (handler != null) {
            handler.post(new t(this, j16));
        }
        this.f281030p.acquire();
    }

    public final void c(um0.h videoDataRenderEnvironment, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(videoDataRenderEnvironment, "videoDataRenderEnvironment");
        m2.j("MicroMsg.X264TransImageReaderEncoder", "start", null);
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        int i19 = this.f281016b / 4;
        this.f281024j = i19;
        int i26 = (this.f281017c * 3) / 2;
        this.f281025k = i26;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i19, i26, 1, 1);
        this.f281019e = imageReaderNewInstance;
        if (imageReaderNewInstance != null) {
            HandlerThread handlerThread = this.f281021g;
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.f281020f = handler;
            imageReaderNewInstance.setOnImageAvailableListener(new u(this), handler);
            Handler handler2 = this.f281020f;
            if (handler2 != null) {
                handler2.post(new v(this, imageReaderNewInstance, videoDataRenderEnvironment, i16, i17, i18));
            }
        }
        m2.j("MicroMsg.X264TransImageReaderEncoder", "initRgb2YuvImageReader, yuv size:[" + this.f281024j + 'x' + this.f281025k + ']', null);
    }

    public final void d() {
        Handler handler;
        m2.j("MicroMsg.X264TransImageReaderEncoder", "stop", null);
        synchronized (this.f281027m) {
            m2.j("MicroMsg.X264TransImageReaderEncoder", "finishEncode, renderYuvCount:" + this.f281028n + ", writeYuvCount:" + this.f281029o, null);
            this.f281026l = true;
            ImageReader imageReader = this.f281019e;
            if (imageReader != null) {
                imageReader.close();
            }
            um0.h hVar = this.f281023i;
            if (hVar != null && (handler = this.f281020f) != null) {
                handler.post(new s(this, hVar));
            }
            com.tencent.mm.plugin.sight.base.h hVar2 = this.f281015a;
            if (hVar2 != null) {
                SightVideoJNI.finishVideoEncode(hVar2.f152663a);
            }
            this.f281021g.quitSafely();
            this.f281019e = null;
        }
    }
}

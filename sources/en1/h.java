package en1;

import android.graphics.SurfaceTexture;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import vn.v1;
import wd5.i;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f222196a;

    /* renamed from: b, reason: collision with root package name */
    public final int f222197b;

    /* renamed from: c, reason: collision with root package name */
    public final int f222198c;

    /* renamed from: d, reason: collision with root package name */
    public Surface f222199d;

    /* renamed from: e, reason: collision with root package name */
    public c f222200e;

    /* renamed from: f, reason: collision with root package name */
    public final q3 f222201f;

    /* renamed from: g, reason: collision with root package name */
    public final HandlerThread f222202g;

    /* renamed from: h, reason: collision with root package name */
    public b f222203h;

    /* renamed from: i, reason: collision with root package name */
    public rm0.c f222204i;

    /* renamed from: j, reason: collision with root package name */
    public SurfaceTexture f222205j;

    /* renamed from: k, reason: collision with root package name */
    public Surface f222206k;

    /* renamed from: l, reason: collision with root package name */
    public um0.h f222207l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f222208m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f222209n;

    /* renamed from: o, reason: collision with root package name */
    public long f222210o;

    /* renamed from: p, reason: collision with root package name */
    public long f222211p;

    /* renamed from: q, reason: collision with root package name */
    public final e4 f222212q;

    public h(int i16, int i17, int i18) {
        boolean zNa;
        this.f222196a = i16;
        this.f222197b = i17;
        this.f222198c = i18;
        String str = "MicroMsg.ScreenCastRenderMgr" + hashCode();
        int i19 = i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, 10);
        this.f222202g = handlerThreadA;
        int i26 = v1.f384945m.f384878x;
        if (i26 == -1) {
            String str2 = z.f182616a;
            zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_use_opengl_render, true);
        } else if (i26 == 1) {
            zNa = true;
        } else if (i26 != 2) {
            zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_use_opengl_render, true);
        } else {
            zNa = false;
        }
        this.f222208m = zNa;
        handlerThreadA.start();
        this.f222201f = new q3(handlerThreadA.getLooper());
        this.f222210o = -1L;
        this.f222211p = -1L;
        this.f222212q = new e4("ScreenCastRenderTimer", (d4) new e(this), true);
    }

    public final void a() {
        um0.h hVar = this.f222207l;
        if (hVar != null) {
            EGLDisplay eGLDisplay = hVar.f374256a;
            EGLSurface eGLSurface = hVar.f374257b;
            if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, hVar.f374258c)) {
                return;
            }
            m2.e("MicroMsg.ScreenCastRenderMgr", "makeEGLCurrent faild ", null);
        }
    }

    public final void b(final di5.a callback) {
        o.g(callback, "callback");
        if (this.f222202g.isAlive()) {
            this.f222201f.post(new Runnable(callback) { // from class: en1.f

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f222194d;

                {
                    o.g(callback, "function");
                    this.f222194d = callback;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f222194d.invoke();
                }
            });
        } else {
            m2.e("MicroMsg.ScreenCastRenderMgr", "queue in error", null);
        }
    }

    public final void c() {
        VirtualDisplay virtualDisplay;
        boolean z16 = this.f222208m;
        int i16 = this.f222197b;
        int i17 = this.f222196a;
        if (z16) {
            this.f222204i = new rm0.c(this.f222196a, this.f222197b, 0, 0, 0, 0, 60, null);
            lm0.c cVar = new lm0.c(false, 20L);
            rm0.c cVar2 = this.f222204i;
            if (cVar2 != null) {
                cVar2.H = cVar.f298746e;
            }
            SurfaceTexture surfaceTexture = new SurfaceTexture(cVar.f298746e);
            this.f222205j = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(i17, i16);
            SurfaceTexture surfaceTexture2 = this.f222205j;
            if (surfaceTexture2 != null) {
                surfaceTexture2.setOnFrameAvailableListener(new g(this));
            }
            this.f222206k = new Surface(this.f222205j);
        } else {
            b bVar = new b(i17, i16);
            this.f222203h = bVar;
            Looper looper = this.f222201f.getLooper();
            o.f(looper, "getLooper(...)");
            ImageReader imageReaderNewInstance = ImageReader.newInstance(i17, i16, 1, 1);
            bVar.f222186c = imageReaderNewInstance;
            if (imageReaderNewInstance != null) {
                imageReaderNewInstance.setOnImageAvailableListener(new a(bVar), new Handler(looper));
            }
            ImageReader imageReader = bVar.f222186c;
            bVar.f222187d = imageReader != null ? imageReader.getSurface() : null;
            b bVar2 = this.f222203h;
            this.f222206k = bVar2 != null ? bVar2.f222187d : null;
        }
        Surface surface = this.f222206k;
        if (surface != null) {
            c cVar3 = this.f222200e;
            if (cVar3 != null && (virtualDisplay = ((cn1.c) cVar3).f25381a.f25403c) != null) {
                virtualDisplay.setSurface(surface);
            }
            long j16 = 1000 / this.f222198c;
            this.f222212q.c(j16, j16);
        }
    }
}

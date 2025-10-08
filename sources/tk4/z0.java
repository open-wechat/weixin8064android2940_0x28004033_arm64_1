package tk4;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Base64;
import android.view.Surface;
import c71.v1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.wcdb.core.Database;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.st2;
import xb0.d4;
import yb0.k3;

/* loaded from: classes14.dex */
public final class z0 extends lf.a {
    public String A;
    public String B;
    public st2 C;
    public String D;
    public String E;
    public ze.f F;
    public ze.e G;
    public boolean H;
    public volatile boolean I;

    /* renamed from: J */
    public boolean f365309J;
    public boolean K;
    public boolean L;
    public volatile boolean M;
    public boolean N;
    public int P;
    public int Q;
    public int R;
    public float S;
    public float T;
    public q U;
    public kf.d V;
    public final t81.r0 W;
    public final b1 X;
    public AtomicBoolean Y;
    public ho4.j0 Z;

    /* renamed from: g */
    public final oh5.g f365310g = oh5.h.a(new r(this));

    /* renamed from: h */
    public final Handler f365311h;

    /* renamed from: i */
    public final HandlerThread f365312i;

    /* renamed from: l1 */
    public final oh5.g f365313l1;

    /* renamed from: m */
    public Surface f365314m;

    /* renamed from: n */
    public m71.e f365315n;

    /* renamed from: o */
    public double f365316o;

    /* renamed from: p */
    public boolean f365317p;

    /* renamed from: p0 */
    public volatile ze.f f365318p0;

    /* renamed from: q */
    public boolean f365319q;

    /* renamed from: r */
    public boolean f365320r;

    /* renamed from: s */
    public long f365321s;

    /* renamed from: t */
    public boolean f365322t;

    /* renamed from: u */
    public boolean f365323u;

    /* renamed from: v */
    public boolean f365324v;

    /* renamed from: w */
    public int f365325w;

    /* renamed from: x */
    public int f365326x;

    /* renamed from: x0 */
    public com.tencent.mm.plugin.webview.model.l0 f365327x0;

    /* renamed from: y */
    public int f365328y;

    /* renamed from: y0 */
    public boolean f365329y0;

    /* renamed from: z */
    public int f365330z;

    public z0() {
        String str = "WebViewVideoThread_" + System.currentTimeMillis();
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, 5);
        this.f365312i = handlerThreadA;
        this.f365316o = 1.0d;
        this.S = 1.0f;
        this.T = 1.0f;
        this.W = new t81.r0();
        this.X = new b1();
        handlerThreadA.start();
        this.f365311h = new Handler(handlerThreadA.getLooper());
        this.f365313l1 = oh5.h.a(s.f365291d);
    }

    public static final void r(z0 z0Var) {
        ho4.j0 j0Var = z0Var.Z;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        z0Var.Z = null;
    }

    public final boolean A(boolean z16, boolean z17) throws JSONException {
        q qVar;
        q qVar2;
        if (this.M && this.N) {
            m2.e(x(), "play, background not allow play", null);
            return true;
        }
        if (this.f365315n == null) {
            return false;
        }
        ah0.v.V(new u0(this));
        if (this.f365323u) {
            m71.e eVar = this.f365315n;
            if (eVar != null && eVar.isPlaying()) {
                m2.j(x(), "video play, video is playing", null);
                if (J() && (qVar2 = this.U) != null) {
                    qVar2.f(z16);
                }
                return true;
            }
        }
        if (!this.f365323u) {
            m2.j(x(), "video play, video not prepared yet, start until prepared", null);
            this.f365324v = true;
            return true;
        }
        m71.e eVar2 = this.f365315n;
        if (eVar2 != null && eVar2.getState() == 5) {
            if (!z17) {
                m2.j(x(), "video has ended playing, do not restart", null);
                return false;
            }
            m2.j(x(), "video play, video has stopped now, try prepare and start when prepared", null);
            B();
            this.f365324v = true;
            return true;
        }
        if (!this.L) {
            m2.j(x(), "video play", null);
            if (this.f365315n != null) {
                if (J() && (qVar = this.U) != null) {
                    qVar.f(z16);
                }
                m71.e eVar3 = this.f365315n;
                if (eVar3 != null) {
                    eVar3.start();
                }
            }
            return true;
        }
        if (!z17) {
            m2.j(x(), "video has ended playing, do not restart", null);
            return false;
        }
        m2.j(x(), "video play, video has ended playing, clear surface and start again", null);
        this.L = false;
        try {
            if (this.f365314m != null && this.f365323u) {
                m2.j(x(), "clearSurfaceTexture", null);
                Surface surface = this.f365314m;
                kotlin.jvm.internal.o.d(surface);
                u(surface);
            }
        } catch (Exception e16) {
            m2.n(x(), e16, "clearSurfaceTexture error", new Object[0]);
        }
        E(this.F);
        if (this.f365315n != null) {
            this.f365322t = true;
            I(this.A);
            String strX = x();
            Object[] objArr = new Object[1];
            m71.e eVar4 = this.f365315n;
            objArr[0] = eVar4 != null ? Integer.valueOf(eVar4.getState()) : null;
            m2.j(strX, "video play, media player state:%s", objArr);
            B();
            this.f365324v = true;
        }
        return true;
    }

    public final void B() {
        q qVar;
        if (this.f365315n != null) {
            m2.j(x(), "video prepare async", null);
            if (J() && (qVar = this.U) != null) {
                qVar.g();
            }
            q qVar2 = this.U;
            if (qVar2 != null) {
                String str = qVar2.f365272a;
                m2.j(str, "onStartDownloadReport", null);
                try {
                    qVar2.d("StartDownload", null);
                } catch (JSONException e16) {
                    m2.e(str, "onStartDownloadReport fail", e16);
                }
            }
            this.f365323u = false;
            this.f365324v = false;
            m71.e eVar = this.f365315n;
            if (eVar != null) {
                eVar.prepareAsync();
            }
            a1 a1Var = this.X.f365230a;
            if (a1Var.f365216d <= 0) {
                boolean z16 = x8.f182599a;
                a1Var.f365216d = System.currentTimeMillis();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1379L, 20L, 1L, false);
            }
        }
    }

    public final void C() {
        gj4.j jVar;
        m2.j(x(), "video release", null);
        ah0.v.V(new w0(this));
        q qVar = this.U;
        if (qVar != null) {
            d dVar = qVar.f365273b;
            Object obj = (dVar == null || (jVar = dVar.f365232a) == null) ? null : jVar.f247396a;
            b bVar = obj instanceof b ? (b) obj : null;
            if (bVar != null) {
                bVar.U3(qVar.f365280i);
            }
            by0.c cVar = qVar.f365283l;
            if (cVar != null) {
                cVar.disable();
            }
            ContentObserver contentObserver = qVar.f365284m;
            String str = qVar.f365272a;
            if (contentObserver != null) {
                try {
                    ContentResolver contentResolver = a3.f181960a.getContentResolver();
                    ContentObserver contentObserver2 = qVar.f365284m;
                    kotlin.jvm.internal.o.d(contentObserver2);
                    contentResolver.unregisterContentObserver(contentObserver2);
                } catch (Throwable th6) {
                    m2.n(str, th6, "unregisterContentObserver", new Object[0]);
                }
            }
            BroadcastReceiver broadcastReceiver = qVar.f365285n;
            if (broadcastReceiver != null) {
                try {
                    a3.f181960a.unregisterReceiver(broadcastReceiver);
                } catch (Throwable th7) {
                    m2.n(str, th7, "unregisterContentObserver", new Object[0]);
                }
            }
            com.tencent.mm.plugin.webview.model.k0 k0Var = qVar.f365286o;
            if (k0Var != null) {
                ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
                ArrayList arrayList = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176796b;
                synchronized (arrayList) {
                    arrayList.remove(k0Var);
                }
            }
            com.tencent.mm.plugin.webview.model.l0 l0Var = qVar.f365287p;
            if (l0Var != null) {
                ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
                ArrayList arrayList2 = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176797c;
                synchronized (arrayList2) {
                    arrayList2.remove(l0Var);
                }
            }
        }
        K();
        D();
        q qVar2 = this.U;
        if (qVar2 != null) {
            qVar2.i();
        }
        this.U = null;
        if (this.V != null) {
            this.V = null;
        }
        Surface surface = this.f365314m;
        if (surface != null) {
            surface.release();
            this.f365314m = null;
        }
        m2.j(x(), "video release handler thread", null);
        this.f365311h.removeCallbacksAndMessages(null);
        this.f365312i.quitSafely();
        q qVar3 = this.U;
        if (qVar3 != null) {
            d dVar2 = qVar3.f365273b;
            gj4.j jVar2 = dVar2 != null ? dVar2.f365232a : null;
            if (jVar2 != null) {
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                jVar2.f247396a = context;
            }
        }
        this.F = null;
        com.tencent.mm.plugin.webview.model.l0 l0Var2 = this.f365327x0;
        if (l0Var2 != null) {
            ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
            ArrayList arrayList3 = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176797c;
            synchronized (arrayList3) {
                arrayList3.remove(l0Var2);
            }
        }
    }

    public final synchronized void D() {
        if (this.f365315n != null) {
            m2.j(x(), "releaseMediaPlayer", null);
            m71.e eVar = this.f365315n;
            if (eVar != null) {
                eVar.q(null);
            }
            m71.e eVar2 = this.f365315n;
            if (eVar2 != null) {
                eVar2.o(null);
            }
            m71.e eVar3 = this.f365315n;
            if (eVar3 != null) {
                eVar3.x(null);
            }
            m71.e eVar4 = this.f365315n;
            if (eVar4 != null) {
                eVar4.i(null);
            }
            m71.e eVar5 = this.f365315n;
            if (eVar5 != null) {
                eVar5.g(null);
            }
            m71.e eVar6 = this.f365315n;
            if (eVar6 != null) {
                eVar6.p(null);
            }
            m71.e eVar7 = this.f365315n;
            if (eVar7 != null) {
                eVar7.stop();
            }
            m71.e eVar8 = this.f365315n;
            if (eVar8 != null) {
                eVar8.reset();
            }
            m71.e eVar9 = this.f365315n;
            if (eVar9 != null) {
                eVar9.release();
            }
        }
        this.f365315n = null;
        this.I = false;
    }

    public final void E(ze.f fVar) {
        this.L = false;
        D();
        v(fVar);
        m71.e eVar = this.f365315n;
        if (eVar != null) {
            eVar.setMute(this.K);
            if (this.f365314m != null) {
                if (this.M) {
                    m2.j(x(), "applyMediaPlayerParams, setSurface, WebViewInBackground", null);
                    return;
                }
                m2.j(x(), "applyMediaPlayerParams, setSurface", null);
                m71.e eVar2 = this.f365315n;
                if (eVar2 != null) {
                    eVar2.setSurface(this.f365314m);
                }
            }
        }
    }

    public final boolean F(Runnable runnable) {
        Handler handler = this.f365311h;
        if (kotlin.jvm.internal.o.b(handler.getLooper(), Looper.myLooper())) {
            runnable.run();
            return true;
        }
        handler.post(runnable);
        return true;
    }

    public final void G(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j(x(), "bitmap recycle " + bitmap, null);
        bitmap.recycle();
    }

    public final void H(long j16) {
        q qVar;
        if (!this.f365323u || this.f365315n == null) {
            this.f365321s = j16;
            return;
        }
        if (J() && (qVar = this.U) != null) {
            qVar.g();
        }
        m71.e eVar = this.f365315n;
        if (eVar != null) {
            this.f365319q = eVar != null ? eVar.isPlaying() : false;
            long jMin = Math.min(this.f365315n != null ? r0.getDuration() : 0, Math.max(0L, j16));
            m2.j(x(), "seek, position:%s, isPlaying:%s", Long.valueOf(jMin), Boolean.valueOf(this.f365319q));
            m71.e eVar2 = this.f365315n;
            if (eVar2 != null) {
                eVar2.seekTo(jMin);
            }
        }
    }

    public final void I(String str) throws JSONException {
        this.D = str;
        m71.e eVar = this.f365315n;
        if (eVar != null) {
            eVar.v(str, this.P);
        }
        q qVar = this.U;
        if (qVar != null) {
            long jI0 = v1.n().i0(str, 0L, Database.DictDefaultMatchValue);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(1379L, 6L, 1L, false);
            if (jI0 > 0) {
                g0Var.idkeyStat(1379L, 7L, 1L, false);
            }
            try {
                JSONObject jSONObjectC = qVar.c();
                jSONObjectC.put("preloadSize", jI0);
                qVar.a("onVideoPreLoadedMetaData", jSONObjectC);
            } catch (JSONException e16) {
                m2.e(qVar.f365272a, "onVideoPreLoadedMetaData fail", e16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean J() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.H     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto Lb
            tk4.q r0 = r1.U     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            monitor-exit(r1)
            return r0
        Le:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tk4.z0.J():boolean");
    }

    public final boolean K() {
        q qVar;
        ah0.v.V(new x0(this));
        m71.e eVar = this.f365315n;
        if (eVar == null) {
            return false;
        }
        ze.f fVar = this.F;
        b1 b1Var = this.X;
        b1Var.getClass();
        a1 a1Var = b1Var.f365230a;
        if (!x8.K0(a1Var.f365228p) && a1Var.f365216d > 0) {
            a1Var.f365223k = System.currentTimeMillis();
            b1Var.b(fVar, eVar, "onMediaPlayerVideoStop");
        }
        if (!this.f365323u) {
            m2.j(x(), "video stop, video not prepared yet, stop video when prepared", null);
            this.f365324v = false;
            return true;
        }
        m2.j(x(), "video stop", null);
        eVar.stop();
        if (J() && (qVar = this.U) != null) {
            qVar.e(true);
        }
        return true;
    }

    @Override // lf.b
    public String b(ze.f invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        F(new d0(invokeContext, this));
        return null;
    }

    @Override // lf.b
    public void f() {
        F(new g0(this));
    }

    @Override // lf.b
    public boolean g(ze.f invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        return true;
    }

    @Override // lf.a, lf.b
    public void j(Surface surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        F(new h0(this, surface));
    }

    @Override // lf.a, lf.b
    public void l(Bitmap bitmap) {
        int i16;
        ze.f fVar = this.f365318p0;
        if (fVar == null) {
            m2.s(x(), "handlePluginScreenshotTaken, invokeContext is null", null);
            return;
        }
        if (bitmap == null) {
            m2.s(x(), "handlePluginScreenshotTaken, bitmap is null", null);
            fVar.e("fail");
            return;
        }
        int i17 = this.Q;
        Bitmap bitmapCreateScaledBitmap = (i17 == 0 || (i16 = this.R) == 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) (this.S * i17), (int) (this.T * i16), false);
        kotlin.jvm.internal.o.d(bitmapCreateScaledBitmap);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        byte[] bArrEncode = Base64.encode(byteArrayOutputStream.toByteArray(), 2);
        kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
        String str = new String(bArrEncode, UTF_8);
        m2.j(x(), "handlePluginScreenshotTaken size=" + str.length(), null);
        HashMap map = new HashMap();
        map.put("image", str);
        fVar.f("ok", map);
        G(bitmap);
        G(bitmapCreateScaledBitmap);
        this.f365318p0 = null;
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        j(new Surface(surfaceTexture));
    }

    public final void s() {
        t81.r0 r0Var;
        if (x8.K0(this.E)) {
            m2.j(x(), "adjust objectFit, no video objectFit", null);
            return;
        }
        if (!this.f365323u || this.f298016f == null || (r0Var = this.W) == null) {
            m2.j(x(), "adjust objectFit, video not prepared", null);
            return;
        }
        if (r0Var.a(this.E, this.Q, this.R, this.f365325w, this.f365326x)) {
            t81.r0 r0Var2 = this.W;
            this.S = r0Var2.f362318h;
            this.T = r0Var2.f362319i;
            m2.j(x(), "adjust objectFit:%s, scale:[%s, %s]", this.E, Float.valueOf(this.S), Float.valueOf(this.T));
            ze.i.c(this.f298016f, this.f298015e, this.f298014d, this.S, this.T);
        }
    }

    public final void t(ze.f fVar) {
        w(fVar);
        rd5.u0 u0Var = rd5.t0.f344539d;
        t tVar = new t(this, fVar);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(tVar, 2000L, false);
    }

    public final void u(Surface surface) {
        EGL egl = EGLContext.getEGL();
        kotlin.jvm.internal.o.e(egl, "null cannot be cast to non-null type javax.microedition.khronos.egl.EGL10");
        EGL10 egl10 = (EGL10) egl;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, null);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, eGLConfigArr, 1, new int[1]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfig, surface, new int[]{12344});
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        egl10.eglSwapBuffers(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
    }

    public final void v(ze.f fVar) {
        m71.e vVar;
        JSONObject jSONObjectA;
        m2.j(x(), "createMediaPlayer", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((fVar == null || (jSONObjectA = fVar.a()) == null) ? false : jSONObjectA.has("localFeedId")) {
            vVar = new com.tencent.mm.plugin.appbrand.video.player.thumb.u();
        } else {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            vVar = new com.tencent.mm.plugin.appbrand.video.player.thumb.v(context);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        m2.j(x(), "createMediaPlayer cost %s", Long.valueOf(jCurrentTimeMillis2));
        b1 b1Var = this.X;
        b1Var.getClass();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(1379L, 10L, 1L, false);
        g0Var.idkeyStat(1379L, 11L, jCurrentTimeMillis2, false);
        b1Var.f365230a.f365213a = jCurrentTimeMillis2;
        this.f365315n = vVar;
        this.f365316o = 1.0d;
        this.I = true;
        if (!this.I) {
            m2.e(x(), "createMediaPlayer, create media player fail", null);
            return;
        }
        m71.e eVar = this.f365315n;
        if (eVar != null) {
            eVar.q(new u(this));
        }
        m71.e eVar2 = this.f365315n;
        if (eVar2 != null) {
            eVar2.o(new v(this));
        }
        m71.e eVar3 = this.f365315n;
        if (eVar3 != null) {
            eVar3.x(new w(this));
        }
        m71.e eVar4 = this.f365315n;
        if (eVar4 != null) {
            eVar4.i(new x(this));
        }
        m71.e eVar5 = this.f365315n;
        if (eVar5 != null) {
            eVar5.g(new y(this));
        }
        m71.e eVar6 = this.f365315n;
        if (eVar6 != null) {
            eVar6.p(new z(this));
        }
        m71.e eVar7 = this.f365315n;
        if (eVar7 != null) {
            eVar7.l(new a0(this));
        }
        m71.e eVar8 = this.f365315n;
        if (eVar8 != null) {
            eVar8.w(new b0(this));
        }
        m71.e eVar9 = this.f365315n;
        if (eVar9 != null) {
            eVar9.y(new c0(this));
        }
        q qVar = this.U;
        if (qVar != null) {
            String str = qVar.f365272a;
            m2.j(str, "onStartPlayerReport", null);
            try {
                qVar.d("StartPlayer", null);
            } catch (JSONException e16) {
                m2.e(str, "onStartPlayerReport fail", e16);
            }
        }
    }

    public final void w(ze.f fVar) {
        if (this.M || !(fVar.getContext() instanceof MMActivity)) {
            return;
        }
        Context context = fVar.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        if (((MMActivity) context).isPaused()) {
            m2.s(x(), "checkPause, onBackGround", null);
            y();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1379L, 0L, 1L, false);
        }
    }

    public final String x() {
        return (String) ((oh5.n) this.f365310g).getValue();
    }

    public final void y() {
        st2 st2Var;
        if (!this.M) {
            String str = this.B;
            if (!(str == null || str.length() == 0) && (st2Var = this.C) != null) {
                com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.u.a(2, st2Var);
            }
        }
        this.M = true;
        x();
        ah0.v.V(new e0(this));
        F(new f0(this));
    }

    public final boolean z() {
        q qVar;
        ah0.v.V(new t0(this));
        m71.e eVar = this.f365315n;
        if (eVar == null) {
            return false;
        }
        if (!this.f365323u) {
            m2.j(x(), "video pause, video not prepared yet, pause video when prepared", null);
            this.f365324v = false;
            return true;
        }
        if (!(eVar != null && eVar.isPlaying())) {
            m2.j(x(), "video pause, video is not playing", null);
            return true;
        }
        m2.j(x(), "video pause", null);
        m71.e eVar2 = this.f365315n;
        if (eVar2 != null) {
            eVar2.pause();
        }
        if (J() && (qVar = this.U) != null) {
            qVar.e(false);
        }
        return true;
    }
}

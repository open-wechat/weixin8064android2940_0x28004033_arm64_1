package pm0;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.jvm.internal.o;
import ql3.f;
import um0.i;

/* loaded from: classes13.dex */
public abstract class c implements GLSurfaceView.Renderer {

    /* renamed from: a */
    public int f328709a;

    /* renamed from: b */
    public int f328710b;

    /* renamed from: c */
    public int f328711c;

    /* renamed from: d */
    public int f328712d;

    /* renamed from: e */
    public final int f328713e;

    /* renamed from: f */
    public final int f328714f;

    /* renamed from: g */
    public rm0.a f328715g;

    /* renamed from: h */
    public byte[] f328716h;

    /* renamed from: i */
    public SurfaceTexture f328717i;

    /* renamed from: j */
    public lm0.c f328718j;

    /* renamed from: k */
    public boolean f328719k;

    /* renamed from: l */
    public boolean f328720l;

    /* renamed from: m */
    public int f328721m;

    /* renamed from: n */
    public int f328722n;

    /* renamed from: o */
    public boolean f328723o;

    /* renamed from: p */
    public final a f328724p;

    /* renamed from: q */
    public l f328725q;

    /* renamed from: r */
    public di5.a f328726r;

    /* renamed from: s */
    public boolean f328727s;

    public c(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f328709a = i16;
        this.f328710b = i17;
        this.f328711c = i18;
        this.f328712d = i19;
        this.f328713e = i26;
        this.f328714f = i27;
        this.f328721m = -1;
        this.f328724p = new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(pm0.c r1, byte[] r2, boolean r3, int r4, java.lang.Object r5) {
        /*
            if (r5 != 0) goto L42
            r4 = r4 & 2
            r5 = 1
            if (r4 == 0) goto L8
            r3 = r5
        L8:
            r1.getClass()
            java.lang.String r4 = "frame"
            kotlin.jvm.internal.o.g(r2, r4)
            if (r3 == 0) goto L33
            byte[] r3 = r1.f328716h
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.M0(r3)
            r4 = 0
            if (r3 != 0) goto L27
            byte[] r3 = r1.f328716h
            if (r3 == 0) goto L24
            int r3 = r3.length
            int r0 = r2.length
            if (r3 != r0) goto L24
            goto L25
        L24:
            r5 = r4
        L25:
            if (r5 != 0) goto L2c
        L27:
            int r3 = r2.length
            byte[] r3 = new byte[r3]
            r1.f328716h = r3
        L2c:
            byte[] r3 = r1.f328716h
            int r5 = r2.length
            java.lang.System.arraycopy(r2, r4, r3, r4, r5)
            goto L35
        L33:
            r1.f328716h = r2
        L35:
            rm0.a r2 = r1.f328715g
            if (r2 == 0) goto L41
            byte[] r1 = r1.f328716h
            kotlin.jvm.internal.o.d(r1)
            r2.q(r1)
        L41:
            return
        L42:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: input"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pm0.c.l(pm0.c, byte[], boolean, int, java.lang.Object):void");
    }

    public static /* synthetic */ void o(c cVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: release");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        cVar.n(z16);
    }

    public abstract rm0.a f();

    public lm0.c g() {
        return this.f328718j;
    }

    public int h() {
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            return aVar.f346955y;
        }
        return 0;
    }

    public int i() {
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            return aVar.f346954x;
        }
        return 0;
    }

    public lm0.c j() {
        return this.f328718j;
    }

    public void k(boolean z16) {
        if (this.f328727s) {
            m2.o("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " initRenderProcInGlesThread, already init", new Object[0]);
            return;
        }
        this.f328720l = z16;
        this.f328715g = f();
        m2.j("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " exec func initGLTextureRender  mirror : " + this.f328723o, null);
        t(this.f328711c, this.f328712d);
        u(this.f328709a, this.f328710b);
        r(this.f328722n);
        m(this.f328723o);
        if (this.f328720l && (this.f328717i == null || this.f328721m <= 0)) {
            this.f328718j = lm0.b.b(false, 12L);
            GLES20.glFinish();
            lm0.c cVar = this.f328718j;
            if (cVar != null) {
                SurfaceTexture surfaceTexture = new SurfaceTexture(cVar.f298746e);
                final l lVar = this.f328725q;
                surfaceTexture.setOnFrameAvailableListener(lVar != null ? new SurfaceTexture.OnFrameAvailableListener(lVar) { // from class: pm0.b

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ l f328708d;

                    {
                        o.g(lVar, "function");
                        this.f328708d = lVar;
                    }

                    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                    public final /* synthetic */ void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                        this.f328708d.invoke(surfaceTexture2);
                    }
                } : null);
                this.f328717i = surfaceTexture;
                lm0.c cVar2 = this.f328718j;
                if ((cVar2 != null ? cVar2.f298746e : -1) <= 0) {
                    m2.j("MicroMsg.Media.AbsSurfaceRenderer", "markCreateExternalTextureFailed", null);
                    f.INSTANCE.t(985L, 55L, 1L);
                }
                m2.o("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " createSurfaceTexture:" + this.f328718j, new Object[0]);
            }
            lm0.c cVar3 = this.f328718j;
            int i16 = cVar3 != null ? cVar3.f298746e : -1;
            this.f328721m = i16;
            rm0.a aVar = this.f328715g;
            if (aVar != null) {
                aVar.r(i16);
            }
        }
        m2.o("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " createSurfaceTexture:" + z16 + ", surfaceTexture:" + this.f328717i, new Object[0]);
        this.f328727s = true;
    }

    public void m(boolean z16) {
        m2.j("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " set mirror: " + z16, null);
        this.f328723o = z16;
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.j(z16);
        }
    }

    public void n(boolean z16) {
        SurfaceTexture surfaceTexture;
        m2.o("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " called release, shouldDestroySurfaceTexture: " + z16 + ", externalTextureObj:" + this.f328718j + ", surfaceTexture:" + this.f328717i, new Object[0]);
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.n();
        }
        lm0.c cVar = this.f328718j;
        if (cVar != null) {
            cVar.close();
        }
        this.f328718j = null;
        GLES20.glFinish();
        if (z16 && (surfaceTexture = this.f328717i) != null) {
            surfaceTexture.release();
        }
        synchronized (this) {
            this.f328717i = null;
        }
        this.f328727s = false;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        if (this.f328719k) {
            m2.j("MicroMsg.Media.AbsSurfaceRenderer", "do clear frame", null);
            this.f328719k = false;
            return;
        }
        if (this.f328716h == null && this.f328721m == -1) {
            m2.e("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " there is no input ,do you dismiss setting input", null);
            return;
        }
        a aVar = this.f328724p;
        aVar.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        aVar.f328705c = jElapsedRealtime;
        if (aVar.f328706d == 0) {
            aVar.f328706d = jElapsedRealtime;
        }
        p();
        a aVar2 = this.f328724p;
        aVar2.f328704b++;
        aVar2.f328703a += SystemClock.elapsedRealtime() - aVar2.f328705c;
        aVar2.f328707e = SystemClock.elapsedRealtime();
        if (this.f328720l) {
            e3 e3Var = tm0.a.f365754a;
            synchronized (e3Var) {
                try {
                    e3Var.c();
                } catch (Exception e16) {
                    m2.n("MicroMsg.PreviewRenderSignal", e16, "markRendering error", new Object[0]);
                }
            }
        }
        di5.a aVar3 = this.f328726r;
        if (aVar3 != null) {
            aVar3.invoke();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        m2.j("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " onSurfaceChanged width:" + i16 + ", height:" + i17, null);
        t(i16, i17);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        m2.j("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " onSurfaceCreated", null);
        i.f374260a.f();
    }

    public void p() {
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.o();
        }
    }

    public void q(l listener) {
        o.g(listener, "listener");
        StringBuilder sb6 = new StringBuilder("glTextureRenderProc is null ?");
        sb6.append(this.f328715g == null);
        m2.o("MicroMsg.Media.AbsSurfaceRenderer", sb6.toString(), new Object[0]);
        rm0.a aVar = this.f328715g;
        if (aVar == null) {
            return;
        }
        aVar.f346948r = listener;
    }

    public void r(int i16) {
        m2.o("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " change rotate ,old degree : " + this.f328722n + " , new degree : " + i16, new Object[0]);
        this.f328722n = i16;
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.s(i16);
        }
    }

    public void s() {
        m2.j("MicroMsg.Media.AbsSurfaceRenderer", "takePhoto", null);
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.f346952v = true;
        }
    }

    public void t(int i16, int i17) {
        m2.o("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " updateDrawViewSize ,width : " + i16 + " , height : " + i17, new Object[0]);
        this.f328711c = i16;
        this.f328712d = i17;
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.u(i16, i17);
        }
    }

    public void u(int i16, int i17) {
        m2.o("MicroMsg.Media.AbsSurfaceRenderer", hashCode() + " updateTextureSize ,width : " + i16 + " , height : " + i17, new Object[0]);
        this.f328709a = i16;
        this.f328710b = i17;
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.w(i16, i17);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(int i16, int i17, int i18, int i19, int i26, int i27, int i28, kotlin.jvm.internal.i iVar) {
        int i29 = (i28 & 1) != 0 ? 0 : i16;
        int i36 = (i28 & 2) == 0 ? i17 : 0;
        this(i29, i36, (i28 & 4) != 0 ? i29 : i18, (i28 & 8) != 0 ? i36 : i19, (i28 & 16) != 0 ? 1 : i26, (i28 & 32) != 0 ? 1 : i27);
    }
}

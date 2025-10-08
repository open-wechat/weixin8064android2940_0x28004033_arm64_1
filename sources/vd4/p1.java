package vd4;

import android.graphics.SurfaceTexture;
import android.hardware.display.DisplayManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Size;
import androidx.lifecycle.n;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tavkit.component.TAVExporter;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class p1 {
    public final v0 A;
    public final ConcurrentHashMap B;
    public long C;
    public boolean D;
    public int E;
    public final long F;
    public int G;
    public e4 H;
    public long I;

    /* renamed from: J */
    public final y0 f381086J;

    /* renamed from: a */
    public final boolean f381087a;

    /* renamed from: b */
    public boolean f381088b;

    /* renamed from: c */
    public pd4.a f381089c;

    /* renamed from: d */
    public boolean f381090d;

    /* renamed from: e */
    public boolean f381091e;

    /* renamed from: f */
    public boolean f381092f = true;

    /* renamed from: g */
    public x1 f381093g;

    /* renamed from: h */
    public boolean f381094h;

    /* renamed from: i */
    public di5.a f381095i;

    /* renamed from: j */
    public boolean f381096j;

    /* renamed from: k */
    public boolean f381097k;

    /* renamed from: l */
    public final boolean f381098l;

    /* renamed from: m */
    public final int f381099m;

    /* renamed from: n */
    public final boolean f381100n;

    /* renamed from: o */
    public final jd4.m f381101o;

    /* renamed from: p */
    public int f381102p;

    /* renamed from: q */
    public int f381103q;

    /* renamed from: r */
    public boolean f381104r;

    /* renamed from: s */
    public i f381105s;

    /* renamed from: t */
    public final p0 f381106t;

    /* renamed from: u */
    public final long f381107u;

    /* renamed from: v */
    public or2.g f381108v;

    /* renamed from: w */
    public v63.d f381109w;

    /* renamed from: x */
    public final a f381110x;

    /* renamed from: y */
    public final oh5.g f381111y;

    /* renamed from: z */
    public final z0 f381112z;

    public p1(boolean z16, boolean z17) {
        this.f381087a = z16;
        this.f381088b = z17;
        nd4.b0 b0Var = nd4.b0.f310384a;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_encode_thread_independence_new, false);
        boolean zC = nd4.b0.c();
        this.f381098l = nd4.b0.o();
        this.f381099m = nd4.b0.r();
        this.f381100n = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_render_mgr_update_render_size, true);
        this.f381101o = new jd4.m();
        this.f381106t = new p0();
        long j16 = 10000;
        this.f381107u = j16;
        this.f381110x = new a(new o1(this));
        this.f381111y = oh5.h.a(a1.f380975d);
        this.f381112z = new z0(this);
        this.A = new v0(this);
        this.B = new ConcurrentHashMap();
        if (nd4.b0.f310396m) {
            this.C = SystemClock.elapsedRealtime();
            if (zNa) {
                e("ENCODE", new hd4.c("encode"));
            }
            id4.b bVarAa = yc4.v.aa();
            boolean z18 = x8.f182599a;
            bVarAa.f269437q = System.currentTimeMillis();
            e("CAMERA", new hd4.c("camera"));
            e("DECODE", new hd4.c("decode"));
            if (zC) {
                e("DECODE_INDEPENDENCE", new hd4.c("D-Independence"));
            }
        } else {
            if (zNa) {
                yc4.v.aa().a("ENCODE", new hd4.c("encode"));
            }
            yc4.v.aa().f269437q = System.currentTimeMillis();
            yc4.v.aa().a("CAMERA", new hd4.c("camera"));
            yc4.v.aa().a("DECODE", new hd4.c("decode"));
            if (zC) {
                yc4.v.aa().a("DECODE_INDEPENDENCE", new hd4.c("D-Independence"));
            }
            f();
        }
        this.F = j16;
        this.f381086J = new y0(this);
        nd4.b0.i();
    }

    public static final void a(p1 p1Var, c0 c0Var, boolean z16) {
        pd4.a aVar;
        Size size;
        p1Var.getClass();
        m2.o("MicroMsg.VoIPRenderMgr", "bindCameraRenderer", new Object[0]);
        if (!p1Var.f381091e) {
            m2.j("MicroMsg.VoIPRenderMgr", "setCameraCaptureBind,  isFace: %s", Boolean.valueOf(z16));
            Size sizeD = p1Var.d();
            if (p1Var.f381089c == null) {
                p1Var.f381089c = new rd4.a(sizeD.getWidth(), sizeD.getHeight());
            }
        }
        SurfaceTexture surfaceTexture = c0Var.f380988f;
        if (surfaceTexture == null || (aVar = p1Var.f381089c) == null) {
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.h(a3.f181960a, "android.permission.CAMERA")) {
            m2.e("MicroMsg.VoIPRenderMgr", "camera start failed casue no permisson", null);
            return;
        }
        if (!p1Var.f381088b) {
            m2.e("MicroMsg.VoIPRenderMgr", "camera not allow to start cause not ready ", null);
            return;
        }
        boolean z17 = aVar.b(p1Var.f381086J, z16) == 1;
        p1Var.f381092f = z17;
        if (z17) {
            rd4.a aVar2 = (rd4.a) aVar;
            aVar2.f344472n = surfaceTexture;
            yc4.v.fa().J(aVar2.f344461c);
            pd4.a aVar3 = p1Var.f381089c;
            if (aVar3 == null || aVar2.f344464f == null) {
                return;
            }
            aVar3.c();
            p1Var.f381091e = true;
            pd4.a aVar4 = p1Var.f381089c;
            if (aVar4 == null || (size = ((rd4.a) aVar4).f344464f) == null) {
                return;
            }
            p1Var.p(size);
        }
    }

    public static final void b(p1 p1Var) {
        or2.f fVar;
        or2.f fVar2;
        if (p1Var.f381097k) {
            return;
        }
        or2.g gVar = p1Var.f381108v;
        final or2.h hVar = null;
        final or2.h hVar2 = (gVar == null || (fVar2 = ((rr2.f) gVar).f348733e) == null) ? null : fVar2.f321497c;
        if (hVar2 == null) {
            return;
        }
        SurfaceTexture st5 = hVar2.f321501d;
        kotlin.jvm.internal.o.f(st5, "st");
        boolean z16 = false;
        q qVar = new q(st5, 0, 0);
        x1 x1Var = p1Var.f381093g;
        if (!(x1Var != null && x1Var.b(qVar))) {
            m2.e("MicroMsg.VoIPRenderMgr", "create surface failed", null);
            return;
        }
        x1 x1Var2 = p1Var.f381093g;
        if (x1Var2 != null) {
            x1Var2.a(qVar, 0);
        }
        p1Var.k(qVar, 0);
        x1 x1Var3 = p1Var.f381093g;
        if (x1Var3 != null) {
            x1Var3.d();
        }
        p0 p0Var = p1Var.f381106t;
        o0 o0Var = p0Var.f381084a;
        o0Var.f381079a = st5;
        o0Var.f381080b = qVar;
        k1 k1Var = new k1(p1Var, qVar);
        hVar2.f321502e = k1Var;
        k1Var.c(hVar2.f321501d);
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: or2.h$$a
            @Override // java.lang.Runnable
            public final void run() {
                hVar2.f321504g.g(n.STARTED);
            }
        });
        or2.g gVar2 = p1Var.f381108v;
        if (gVar2 != null && (fVar = ((rr2.f) gVar2).f348734f) != null) {
            hVar = fVar.f321497c;
        }
        if (hVar == null) {
            return;
        }
        SurfaceTexture st6 = hVar.f321501d;
        kotlin.jvm.internal.o.f(st6, "st");
        q qVar2 = new q(st6, 0, 0);
        x1 x1Var4 = p1Var.f381093g;
        if (x1Var4 != null && x1Var4.b(qVar2)) {
            z16 = true;
        }
        if (z16) {
            x1 x1Var5 = p1Var.f381093g;
            if (x1Var5 != null) {
                x1Var5.a(qVar2, 1);
            }
            p1Var.k(qVar2, 1);
            o0 o0Var2 = p0Var.f381085b;
            o0Var2.f381079a = st6;
            o0Var2.f381080b = qVar2;
            l1 l1Var = new l1(p1Var, qVar2);
            hVar.f321502e = l1Var;
            l1Var.c(hVar.f321501d);
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: or2.h$$a
                @Override // java.lang.Runnable
                public final void run() {
                    hVar.f321504g.g(n.STARTED);
                }
            });
            p1Var.f381097k = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r3 = this;
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            int r0 = com.tencent.mm.ui.nk.l(r0)
            r1 = 1
            if (r0 == 0) goto L1b
            if (r0 == r1) goto L18
            r2 = 2
            if (r0 == r2) goto L15
            r2 = 3
            if (r0 == r2) goto L12
            goto L1b
        L12:
            r0 = 270(0x10e, float:3.78E-43)
            goto L1c
        L15:
            r0 = 180(0xb4, float:2.52E-43)
            goto L1c
        L18:
            r0 = 90
            goto L1c
        L1b:
            r0 = 0
        L1c:
            r3.f381102p = r0
            jd4.m r2 = r3.f381101o
            r2.b(r1, r0)
            jd4.k r0 = r2.f279445a
            r1 = 25
            r0.a(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vd4.p1.c():void");
    }

    public final Size d() {
        vn.d dVar;
        int i16;
        int i17;
        vn.d dVar2;
        int i18;
        int i19;
        Size sizeI = nd4.b0.i();
        if (sizeI != null) {
            return sizeI;
        }
        int iE = nd4.d0.e(a3.f181960a);
        int iA = vn.r.a();
        boolean z16 = (((iE >= 4 && (iA & 1024) != 0 && (iA & 255) >= 26) && (iA & 255) >= 30) && (iA & 255) >= 60) && v2protocal.f();
        vn.e eVar = vn.v1.f384934b;
        int i26 = eVar.D;
        int i27 = TAVExporter.VIDEO_EXPORT_WIDTH;
        int i28 = 1280;
        boolean z17 = i26 == 2 || ((i16 = (dVar = eVar.f384776i).f384760f) != 0 && i16 < 1280 && (i17 = dVar.f384761g) != 0 && i17 < 720 && (i18 = (dVar2 = eVar.f384778k).f384760f) != 0 && i18 < 1280 && (i19 = dVar2.f384761g) != 0 && i19 < 720);
        int i29 = eVar.F;
        ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_hwparam_for_mac, 0);
        boolean z18 = eVar.G == 1 || z16;
        boolean z19 = i29 == 1 || z16;
        if (z17) {
            nd4.d0.c("MicroMsg.VoipRendererHelper", "hseasun:Close the 720p force due to configuration from svr");
            z19 = false;
            z18 = false;
        }
        if (v55.c1.f378898a.i(v55.y.RepairerConfig_VOIP_ForceHardEncode_Int, 0) == 3) {
            z18 = true;
        }
        if (!(z18 ? true : z19)) {
            i28 = 640;
            i27 = 480;
        }
        return new Size(i28, i27);
    }

    public final void e(String type, hd4.c thread) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(thread, "thread");
        m2.j("MicroMsg.VoIPRenderMgr", "generateThread new ".concat(type), null);
        this.B.put(type + '_' + this.C, thread);
    }

    public final void f() {
        v63.d dVar = new v63.d(a3.f181960a);
        this.f381109w = dVar;
        dVar.f379358g = new b1(this);
        dVar.enable();
        a3.f181960a.getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), true, this.f381110x);
        ((DisplayManager) ((oh5.n) this.f381111y).getValue()).registerDisplayListener(this.f381112z, null);
        Size sizeD = d();
        x1 x1Var = new x1(c1.f381001d);
        this.f381093g = x1Var;
        int width = sizeD.getWidth();
        int height = sizeD.getHeight();
        di5.p pVar = x1Var.f381146a;
        x1Var.f381147b = new c0(width, height, pVar);
        x1Var.f381148c = new d2(true, pVar);
        x1Var.f381149d = new n0(pVar);
        x1Var.f381150e = new h(pVar);
        x1 x1Var2 = this.f381093g;
        if (x1Var2 != null) {
            d1 d1Var = new d1(this);
            d2 d2Var = x1Var2.f381148c;
            if (d2Var != null) {
                d2Var.f381078s = d1Var;
            }
            n0 n0Var = x1Var2.f381149d;
            if (n0Var != null) {
                n0Var.f381078s = d1Var;
            }
            h hVar = x1Var2.f381150e;
            if (hVar != null) {
                hVar.f381078s = d1Var;
            }
        }
        c0 c0Var = x1Var2 != null ? x1Var2.f381147b : null;
        if (c0Var != null) {
            c0Var.f380998p = new e1(this);
        }
        if (x1Var2 != null) {
            g1 g1Var = new g1(this);
            c0 c0Var2 = x1Var2.f381147b;
            if (c0Var2 != null) {
                c0Var2.b(new r(c0Var2, new s1(x1Var2, g1Var)));
            }
            c0 c0Var3 = x1Var2.f381147b;
            if (c0Var3 != null) {
                m2.j("MicroMsg.PboSurfaceRender", "start", null);
                c0Var3.b(new y(c0Var3));
            }
        }
        c();
        nd4.a0 a0Var = nd4.a0.f310378a;
        nd4.a0.f310381d = 0;
        nd4.a0.f310379b = 0;
        nd4.a0.f310380c = 0;
        nd4.a0.f310383f = nd4.b0.j();
        if (nd4.b0.f310395l) {
            this.A.alive();
        }
    }

    public final boolean g() {
        long j16 = this.I;
        if (j16 == 0) {
            return false;
        }
        boolean z16 = x8.f182599a;
        if (System.currentTimeMillis() - j16 <= this.F) {
            return false;
        }
        m2.j("MicroMsg.VoIPRenderMgr", "current camera is open but has no video ", null);
        return true;
    }

    public final boolean h() {
        long j16 = this.I;
        if (j16 == 0) {
            return false;
        }
        boolean z16 = x8.f182599a;
        if (System.currentTimeMillis() - j16 <= this.F) {
            return false;
        }
        m2.j("MicroMsg.VoIPRenderMgr", "current camera is open but has no video ", null);
        return true;
    }

    public final void i(boolean z16) {
        if (!z16) {
            x1 x1Var = this.f381093g;
            if (x1Var != null) {
                x1Var.d();
                return;
            }
            return;
        }
        x1 x1Var2 = this.f381093g;
        if (x1Var2 != null) {
            n0 n0Var = x1Var2.f381149d;
            if (n0Var != null) {
                m2.o(n0Var.f381063d, "pauseRender", new Object[0]);
                n0Var.f381064e = false;
            }
            d2 d2Var = x1Var2.f381148c;
            if (d2Var != null) {
                m2.o(d2Var.f381063d, "pauseRender", new Object[0]);
                d2Var.f381064e = false;
            }
        }
    }

    public final void j(q renderGLSurface, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(renderGLSurface, "renderGLSurface");
        renderGLSurface.d(0, 0, i16, i17);
        x1 x1Var = this.f381093g;
        if (x1Var != null) {
            d2 d2Var = x1Var.f381148c;
            if (d2Var != null) {
                if (i18 == 0) {
                    d2Var.f381066g = renderGLSurface;
                } else {
                    d2Var.f381067h = renderGLSurface;
                }
            }
            n0 n0Var = x1Var.f381149d;
            if (n0Var != null) {
                if (i18 == 0) {
                    n0Var.f381066g = renderGLSurface;
                } else {
                    n0Var.f381067h = renderGLSurface;
                }
            }
        }
        if (x1Var != null) {
            x1Var.d();
        }
    }

    public final void k(q renderGLSurface, int i16) {
        kotlin.jvm.internal.o.g(renderGLSurface, "renderGLSurface");
        x1 x1Var = this.f381093g;
        if (x1Var != null) {
            d2 d2Var = x1Var.f381148c;
            if (d2Var != null) {
                if (i16 == 0) {
                    d2Var.f381066g = renderGLSurface;
                } else {
                    d2Var.f381067h = renderGLSurface;
                }
            }
            n0 n0Var = x1Var.f381149d;
            if (n0Var != null) {
                if (i16 == 0) {
                    n0Var.f381066g = renderGLSurface;
                } else {
                    n0Var.f381067h = renderGLSurface;
                }
            }
        }
        if (x1Var != null) {
            x1Var.d();
        }
    }

    public final void l(boolean z16) {
        m2.j("MicroMsg.VoIPRenderMgr", "pause local video trans", null);
        yc4.v.aa().f269429i = Boolean.valueOf(z16);
    }

    public final void m() {
        hd4.c cVarL = yc4.v.fa().l("CAMERA");
        if (cVarL != null) {
            cVarL.b(new j1(this));
        }
    }

    public final void n() {
        if (nd4.b0.f310395l) {
            this.A.dead();
        }
        this.f381088b = false;
        this.f381104r = true;
        m2.j("MicroMsg.VoIPRenderMgr", "release voip render mgr ", null);
        e4 e4Var = this.H;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.H;
        if (e4Var2 != null) {
            e4Var2.quitSafely();
        }
        this.H = null;
        v63.d dVar = this.f381109w;
        if (dVar != null) {
            dVar.disable();
        }
        v63.d dVar2 = this.f381109w;
        if (dVar2 != null) {
            dVar2.f379358g = null;
        }
        p0 p0Var = this.f381106t;
        o0 o0Var = p0Var.f381085b;
        o0Var.f381079a = null;
        o0 o0Var2 = p0Var.f381084a;
        o0Var2.f381079a = null;
        o0Var2.f381080b = null;
        o0Var.f381080b = null;
        this.f381108v = null;
        nd4.a0 a0Var = nd4.a0.f310378a;
        nd4.a0.f310381d = 0;
        nd4.a0.f310379b = 0;
        nd4.a0.f310380c = 0;
        nd4.a0.f310383f = nd4.b0.j();
        a3.f181960a.getContentResolver().unregisterContentObserver(this.f381110x);
        ((DisplayManager) ((oh5.n) this.f381111y).getValue()).unregisterDisplayListener(this.f381112z);
        x1 x1Var = this.f381093g;
        if (x1Var != null) {
            m1 m1Var = new m1(this);
            c0 c0Var = x1Var.f381147b;
            if (c0Var != null) {
                c0Var.b(new w1(x1Var, m1Var));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r7) {
        /*
            r6 = this;
            pd4.a r0 = r6.f381089c
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lf
            rd4.a r0 = (rd4.a) r0
            boolean r0 = r0.f344459a
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = r1
            goto L10
        Lf:
            r0 = r2
        L10:
            r3 = 4
            if (r7 == 0) goto L2b
            r4 = 90
            if (r7 == r4) goto L25
            r4 = 180(0xb4, float:2.52E-43)
            if (r7 == r4) goto L23
            r4 = 270(0x10e, float:3.78E-43)
            if (r7 == r4) goto L20
            goto L2b
        L20:
            if (r0 == 0) goto L27
            goto L29
        L23:
            r7 = 3
            goto L2c
        L25:
            if (r0 == 0) goto L29
        L27:
            r7 = 2
            goto L2c
        L29:
            r7 = r3
            goto L2c
        L2b:
            r7 = r2
        L2c:
            com.tencent.mm.plugin.voip.model.i2 r0 = yc4.v.fa()
            id4.b r4 = yc4.v.aa()
            java.lang.String r4 = r4.f269425e
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r5)
            java.lang.String r5 = "toLowerCase(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            java.lang.String r5 = "ipad"
            boolean r4 = wk5.n0.y(r4, r5, r1)
            if (r4 == 0) goto L4b
            goto L6c
        L4b:
            id4.b r4 = yc4.v.aa()
            boolean r4 = r4.c()
            if (r4 == 0) goto L6d
            boolean r4 = nd4.b0.f310389f
            if (r4 == 0) goto L6d
            id4.b r4 = yc4.v.aa()
            boolean r4 = r4.f269426f
            if (r4 == 0) goto L6c
            boolean r4 = nd4.b0.f310389f
            if (r4 == 0) goto L6a
            boolean r4 = nd4.b0.f310390g
            if (r4 == 0) goto L6a
            r1 = r2
        L6a:
            if (r1 != 0) goto L6d
        L6c:
            r2 = r7
        L6d:
            com.tencent.mm.plugin.voip.model.e3 r7 = r0.f166574a
            com.tencent.mm.plugin.voip.model.g1 r7 = r7.f166394a
            r7.getClass()
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r3)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
            byte r1 = (byte) r2
            r0.put(r1)
            com.tencent.mm.plugin.voip.model.v2protocal r7 = r7.f166478x
            r1 = 21
            byte[] r0 = r0.array()
            int r7 = r7.setAppCmd(r1, r0, r3)
            if (r7 >= 0) goto La3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "voipContext setOrientation ret:"
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "MicroMsg.Voip.VoipContext"
            nd4.d0.c(r0, r7)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vd4.p1.o(int):void");
    }

    public final void p(Size size) {
        x1 x1Var = this.f381093g;
        if (x1Var != null) {
            Size size2 = new Size(size.getHeight(), size.getWidth());
            c0 c0Var = x1Var.f381147b;
            if (c0Var != null) {
                c0Var.d(size2);
                d2 d2Var = x1Var.f381148c;
                if (d2Var != null) {
                    d2Var.l(size2);
                }
                h hVar = x1Var.f381150e;
                if (hVar != null) {
                    hVar.l(size2);
                }
            }
        }
        jd4.q qVar = jd4.q.f279496a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(size.getHeight());
        sb6.append(':');
        sb6.append(size.getWidth());
        String string = sb6.toString();
        kotlin.jvm.internal.o.g(string, "<set-?>");
        jd4.q.f279501f = string;
    }

    public final void q(boolean z16) {
        x1 x1Var = this.f381093g;
        if (x1Var != null) {
            c0 c0Var = x1Var.f381147b;
            if (c0Var != null) {
                c0Var.f380990h = !z16;
            }
            h hVar = x1Var.f381150e;
            if (hVar == null) {
                return;
            }
            hVar.f381064e = !z16;
        }
    }
}

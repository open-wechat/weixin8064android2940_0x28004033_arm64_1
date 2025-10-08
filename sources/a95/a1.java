package a95;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;

/* loaded from: classes13.dex */
public final class a1 {

    /* renamed from: a */
    public final b95.x f1811a;

    /* renamed from: b */
    public final b95.w f1812b;

    /* renamed from: c */
    public final int f1813c;

    /* renamed from: d */
    public final g95.n f1814d;

    /* renamed from: e */
    public int f1815e;

    /* renamed from: f */
    public final kotlinx.coroutines.x0 f1816f;

    /* renamed from: g */
    public di5.a f1817g;

    /* renamed from: h */
    public s f1818h;

    /* renamed from: i */
    public final n95.d f1819i;

    /* renamed from: j */
    public boolean f1820j;

    /* renamed from: k */
    public boolean f1821k;

    /* renamed from: l */
    public ConcurrentHashMap f1822l;

    /* renamed from: m */
    public final i95.l f1823m;

    /* renamed from: n */
    public final i95.k f1824n;

    /* renamed from: o */
    public final i95.i f1825o;

    /* renamed from: p */
    public final i95.i f1826p;

    /* renamed from: q */
    public final oh5.g f1827q;

    /* renamed from: r */
    public final oh5.g f1828r;

    /* renamed from: s */
    public final c95.c f1829s;

    /* renamed from: t */
    public final h95.h f1830t;

    /* renamed from: u */
    public final b95.v f1831u;

    /* renamed from: v */
    public final oh5.g f1832v;

    /* renamed from: w */
    public final SparseArray f1833w;

    /* renamed from: x */
    public t f1834x;

    public a1(b95.x hwCodecManager, b95.w codecParamsChange, List list) {
        kotlin.jvm.internal.o.g(hwCodecManager, "hwCodecManager");
        kotlin.jvm.internal.o.g(codecParamsChange, "codecParamsChange");
        this.f1811a = hwCodecManager;
        this.f1812b = codecParamsChange;
        this.f1813c = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_ilink_renderhandlerclose, 0);
        g95.n nVar = new g95.n();
        this.f1814d = nVar;
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
        int i16 = xk5.a.f424571f;
        kotlinx.coroutines.l.d(x0VarA, null, null, new h0(this, xk5.c.d(2, xk5.d.f424575g), null), 3, null);
        this.f1816f = x0VarA;
        kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a.plus(r3.a(null, 1, null)));
        oh5.h.a(new l0(this));
        this.f1819i = new n95.d();
        this.f1822l = new ConcurrentHashMap();
        this.f1823m = new i95.l();
        this.f1824n = new i95.k();
        this.f1825o = new i95.i();
        this.f1826p = new i95.i();
        oh5.i iVar = oh5.i.f319905f;
        this.f1827q = oh5.h.b(iVar, i0.f1874d);
        this.f1828r = oh5.h.b(iVar, v0.f1958d);
        c95.c cVar = new c95.c(nVar.f236929o, new x(this));
        this.f1829s = cVar;
        h95.h hVar = new h95.h();
        this.f1830t = hVar;
        this.f1831u = new b95.v(false, true, true, hwCodecManager, cVar, nVar.f236930p, hVar, list, new z0(this));
        this.f1832v = oh5.h.b(iVar, new b0(this));
        this.f1833w = new SparseArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(a95.a1 r19, int r20, m95.d r21, di5.p r22) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a95.a1.a(a95.a1, int, m95.d, di5.p):boolean");
    }

    public final void b(int i16, k95.h infoHolder) {
        kotlin.jvm.internal.o.g(infoHolder, "infoHolder");
        m2.j("MicroMsg.MVR.VoIPMPRenderLogic", "bindRenderTarget mid " + i16 + ", holder " + infoHolder, null);
        this.f1814d.f236930p.a(i16, infoHolder);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(int r8, h95.e r9, di5.p r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof a95.d0
            if (r0 == 0) goto L13
            r0 = r11
            a95.d0 r0 = (a95.d0) r0
            int r1 = r0.f1852h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1852h = r1
            goto L18
        L13:
            a95.d0 r0 = new a95.d0
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f1850f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f1852h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r8 = r0.f1849e
            java.lang.Object r9 = r0.f1848d
            a95.a1 r9 = (a95.a1) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8b
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r11)
            android.util.SparseArray r11 = r7.f1833w
            java.lang.Object r11 = r11.get(r8)
            a95.u r11 = (a95.u) r11
            java.lang.String r2 = "MicroMsg.MVR.VoIPMPRenderLogic"
            r4 = 0
            if (r11 == 0) goto L67
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getOesSurfaceTexture: get "
            r5.<init>(r6)
            r5.append(r8)
            java.lang.String r6 = " from cache"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r4)
            a95.e0 r5 = new a95.e0
            r5.<init>(r10, r11)
            android.graphics.SurfaceTexture r11 = r11.f1950a
            r11.setOnFrameAvailableListener(r5)
            if (r11 != 0) goto L94
        L67:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r5 = "getOesSurfaceTexture: gen tex for "
            r11.<init>(r5)
            r11.append(r8)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r4)
            a95.g0 r11 = new a95.g0
            r11.<init>(r7, r10, r4)
            r0.f1848d = r7
            r0.f1849e = r8
            r0.f1852h = r3
            java.lang.Object r11 = kotlinx.coroutines.l.g(r9, r11, r0)
            if (r11 != r1) goto L8a
            return r1
        L8a:
            r9 = r7
        L8b:
            a95.u r11 = (a95.u) r11
            android.util.SparseArray r9 = r9.f1833w
            r9.put(r8, r11)
            android.graphics.SurfaceTexture r11 = r11.f1950a
        L94:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: a95.a1.c(int, h95.e, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(int r27, int r28, int r29, int r30, boolean r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a95.a1.d(int, int, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(boolean z16) {
        m2.j("MicroMsg.MVR.VoIPMPRenderLogic", "pauseCam: new value " + z16, null);
        this.f1821k = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r5, int r6, h95.e r7, di5.p r8, kotlin.coroutines.Continuation r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof a95.x0
            if (r0 == 0) goto L13
            r0 = r9
            a95.x0 r0 = (a95.x0) r0
            int r1 = r0.f1969h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1969h = r1
            goto L18
        L13:
            a95.x0 r0 = new a95.x0
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.f1967f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f1969h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r6 = r0.f1966e
            java.lang.Object r5 = r0.f1965d
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            a95.y0 r9 = new a95.y0
            r9.<init>(r4, r5, r8)
            r0.f1965d = r5
            r0.f1966e = r6
            r0.f1969h = r3
            java.lang.Object r9 = r4.c(r6, r7, r9, r0)
            if (r9 != r1) goto L4a
            return r1
        L4a:
            android.graphics.SurfaceTexture r9 = (android.graphics.SurfaceTexture) r9
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "surfaceTextureScope: get "
            r7.<init>(r8)
            r7.append(r9)
            java.lang.String r8 = " for "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = " with tag "
            r7.append(r6)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6 = 0
            java.lang.String r7 = "MicroMsg.MVR.VoIPMPRenderLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a95.a1.f(java.lang.String, int, h95.e, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void g(int i16, k95.h infoHolder) {
        kotlin.jvm.internal.o.g(infoHolder, "infoHolder");
        m2.j("MicroMsg.MVR.VoIPMPRenderLogic", "unbindRenderTarget() called with: memberId = " + i16 + ", infoHolder = " + infoHolder, null);
        this.f1814d.f236930p.c(i16, infoHolder);
    }
}

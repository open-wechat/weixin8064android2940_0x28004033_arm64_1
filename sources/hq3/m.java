package hq3;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.plugin.shake.ui.ShakeReportUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import eq3.h0;
import eq3.x;
import eq3.z;
import nt0.n8;
import ru0.p;

/* loaded from: classes9.dex */
public class m extends z implements u0 {

    /* renamed from: u, reason: collision with root package name */
    public static int f264386u;

    /* renamed from: e, reason: collision with root package name */
    public b f264387e;

    /* renamed from: f, reason: collision with root package name */
    public int f264388f;

    /* renamed from: g, reason: collision with root package name */
    public final d f264389g;

    /* renamed from: h, reason: collision with root package name */
    public long f264390h;

    /* renamed from: i, reason: collision with root package name */
    public final q3 f264391i;

    /* renamed from: m, reason: collision with root package name */
    public int f264392m;

    /* renamed from: n, reason: collision with root package name */
    public String f264393n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f264394o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f264395p;

    /* renamed from: q, reason: collision with root package name */
    public ru0.e f264396q;

    /* renamed from: r, reason: collision with root package name */
    public float f264397r;

    /* renamed from: s, reason: collision with root package name */
    public float f264398s;

    /* renamed from: t, reason: collision with root package name */
    public final ru0.c f264399t;

    public m(x xVar) {
        super(xVar);
        this.f264389g = new d();
        this.f264390h = 0L;
        this.f264391i = new q3();
        this.f264392m = 0;
        this.f264393n = "";
        this.f264394o = false;
        this.f264395p = false;
        this.f264397r = -85.0f;
        this.f264398s = -1000.0f;
        this.f264399t = new j(this);
    }

    @Override // eq3.z
    public void a() {
        n8.e().s(1250, this);
        ru0.e eVar = this.f264396q;
        if (eVar != null) {
            ((p) eVar).k(this.f264399t);
        }
        h();
        this.f223185d = null;
    }

    @Override // eq3.z
    public void b() {
        f264386u = h0.fa().f264350b;
        this.f264390h = h0.fa().f264351c;
        this.f264397r = h0.fa().f264352d;
        this.f264398s = h0.fa().f264353e;
        n8.e().a(1250, this);
        g();
    }

    @Override // eq3.z
    public void c() {
        ru0.e eVar = this.f264396q;
        if (eVar != null) {
            ((p) eVar).k(this.f264399t);
        }
    }

    @Override // eq3.z
    public void d() {
        ru0.e eVar = this.f264396q;
        if (eVar != null) {
            ((p) eVar).i(this.f264399t, true);
            c1.e(22, 10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    @Override // eq3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e() throws java.lang.Throwable {
        /*
            r10 = this;
            r10.b()
            r10.h()
            ru0.e r0 = r10.f264396q
            if (r0 != 0) goto Ld
            r10.g()
        Ld:
            ru0.e r0 = r10.f264396q
            ru0.c r1 = r10.f264399t
            ru0.p r0 = (ru0.p) r0
            r2 = 1
            r0.h(r1, r2)
            r0 = 22
            r1 = 10
            com.tencent.mm.plugin.report.service.c1.e(r0, r1)
            hq3.c r0 = eq3.h0.fa()
            r0.getClass()
            java.lang.String r1 = "key_shake_card_item"
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            r4 = 0
            if (r3 == 0) goto L30
            goto L3f
        L30:
            java.util.Map r0 = r0.f264349a
            java.util.HashMap r0 = (java.util.HashMap) r0
            boolean r3 = r0.containsKey(r1)
            if (r3 == 0) goto L3f
            java.lang.Object r0 = r0.get(r1)
            goto L40
        L3f:
            r0 = r4
        L40:
            long r5 = java.lang.System.currentTimeMillis()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r7
            long r7 = r10.f264390h
            long r5 = r5 - r7
            java.lang.String r3 = "MicroMsg.ShakeCardService"
            if (r0 == 0) goto L7a
            boolean r9 = r0 instanceof hq3.d
            if (r9 == 0) goto L7a
            hq3.d r0 = (hq3.d) r0
            eq3.x r2 = r10.f223185d
            com.tencent.mm.plugin.shake.ui.ShakeReportUI r2 = (com.tencent.mm.plugin.shake.ui.ShakeReportUI) r2
            r5 = 1250(0x4e2, float:1.752E-42)
            r6 = 1
            r2.Q6(r5, r0, r6)
            hq3.c r0 = eq3.h0.fa()
            r0.getClass()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L6d
            goto L74
        L6d:
            java.util.Map r0 = r0.f264349a
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r1, r4)
        L74:
            java.lang.String r0 = "getlbscard return data is no empty, don't do doNetSceneShakeCard, return ok"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            return
        L7a:
            r0 = 0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            com.tencent.mm.sdk.platformtools.q3 r8 = r10.f264391i
            if (r7 != 0) goto L83
            goto L87
        L83:
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L89
        L87:
            r0 = r2
            goto Laa
        L89:
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            int r1 = r10.f264392m
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r5 = 11666(0x2d92, float:1.6348E-41)
            r0.c(r5, r1)
            hq3.k r0 = new hq3.k
            r0.<init>(r10)
            r5 = 3000(0xbb8, double:1.482E-320)
            r8.postDelayed(r0, r5)
            java.lang.String r0 = "ShakeCardService do not doNetSceneShakeCard, because time is not expire"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            r0 = 0
        Laa:
            if (r0 == 0) goto Ldc
            boolean r0 = r10.f264394o
            if (r0 == 0) goto Lb6
            java.lang.String r0 = "ShakeCardService is doing netscene, return"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            return
        Lb6:
            float r0 = r10.f264397r
            r1 = -1029046272(0xffffffffc2aa0000, float:-85.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto Lcb
            float r0 = r10.f264398s
            r1 = -998637568(0xffffffffc47a0000, float:-1000.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Lc7
            goto Lcb
        Lc7:
            r10.f()
            goto Ldc
        Lcb:
            r10.f264395p = r2
            java.lang.String r0 = "ShakeCardService location is not geted, wait 4 second"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            hq3.l r0 = new hq3.l
            r0.<init>(r10)
            r1 = 4000(0xfa0, double:1.9763E-320)
            r8.postDelayed(r0, r1)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hq3.m.e():void");
    }

    public final void f() {
        if (this.f264394o) {
            m2.j("MicroMsg.ShakeCardService", "ShakeCardService is doing doNetSceneShakeCard, return", null);
            return;
        }
        this.f264394o = true;
        this.f264395p = false;
        m2.j("MicroMsg.ShakeCardService", "ShakeCardService do doNetSceneShakeCard", null);
        this.f264387e = new b(this.f264398s, this.f264397r, this.f264392m, this.f264393n);
        n8.e().g(this.f264387e);
    }

    public final void g() {
        ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
        p pVarD = p.d();
        this.f264396q = pVarD;
        pVarD.i(this.f264399t, true);
        c1.e(22, 10);
    }

    public void h() {
        if (this.f264387e != null) {
            n8.e().d(this.f264387e);
        }
    }

    public final void i() {
        long jE;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        int i16 = f264386u;
        int i17 = 0;
        if (i16 >= 0 && i16 <= 5) {
            m2.j("MicroMsg.ShakeCardService", "ShakeCardService frequency_level is valid", null);
            int i18 = f264386u;
            if (i18 == 1) {
                i17 = 10;
            } else if (i18 == 2) {
                i17 = 30;
            } else if (i18 == 3) {
                i17 = 60;
            } else if (i18 == 4) {
                i17 = 120;
            } else if (i18 == 5) {
                i17 = 240;
            }
            jE = i17;
        } else {
            m2.j("MicroMsg.ShakeCardService", "ShakeCardService frequency_level is not valid", null);
            jE = iq3.a.e(iq3.a.b());
        }
        m2.j("MicroMsg.ShakeCardService", "ShakeCardService updateWaitingTime wait nextInterval is " + jE, null);
        this.f264390h = jCurrentTimeMillis + jE;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        if (n1Var instanceof b) {
            d dVar = ((b) n1Var).f264348f;
            d dVar2 = this.f264389g;
            dVar2.getClass();
            int i18 = dVar.f264355a;
            dVar2.f264355a = i18;
            dVar2.f264356b = dVar.f264356b;
            dVar2.f264357c = dVar.f264357c;
            dVar2.f264358d = dVar.f264358d;
            dVar2.f264359e = dVar.f264359e;
            dVar2.f264360f = dVar.f264360f;
            dVar2.f264361g = dVar.f264361g;
            dVar2.f264362h = dVar.f264362h;
            dVar2.f264363i = dVar.f264363i;
            dVar2.f264364j = dVar.f264364j;
            dVar2.f264365k = dVar.f264365k;
            dVar2.f264366l = dVar.f264366l;
            dVar2.f264367m = dVar.f264367m;
            dVar2.f264368n = dVar.f264368n;
            dVar2.f264369o = dVar.f264369o;
            dVar2.f264370p = dVar.f264370p;
            this.f264388f = i18;
            m2.j("MicroMsg.ShakeCardService", "ShakeCardService onSceneEnd()  action_type:" + this.f264388f + "  frequency_level:" + f264386u + " control_flag:" + dVar2.f264363i, null);
            if (i16 == 0 && i17 == 0) {
                f264386u = dVar2.f264362h;
                m2.j("MicroMsg.ShakeCardService", "ShakeCardService onSceneEnd is OK ", null);
                x xVar = this.f223185d;
                if (xVar != null) {
                    ((ShakeReportUI) xVar).Q6(1250, dVar2, 1L);
                }
                i();
            } else if (!(i16 == 5 && i17 == -1) && (i16 != 4 || i17 == 0)) {
                m2.j("MicroMsg.ShakeCardService", "ShakeCardService onSceneEnd errType is " + i16 + " errCode is " + i17, null);
                x xVar2 = this.f223185d;
                if (xVar2 != null) {
                    ((ShakeReportUI) xVar2).Q6(1250, dVar2, 2L);
                }
                i();
            } else {
                m2.j("MicroMsg.ShakeCardService", "ShakeCardService onSceneEnd errType is " + i16 + " errCode is " + i17, null);
                x xVar3 = this.f223185d;
                if (xVar3 != null) {
                    ((ShakeReportUI) xVar3).Q6(1250, dVar2, 2L);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                long jE = iq3.a.e(iq3.a.b());
                m2.j("MicroMsg.ShakeCardService", "ShakeCardService onSceneEnd wait nextInterval is " + jE, null);
                this.f264390h = jCurrentTimeMillis + jE;
            }
            h0.fa().f264350b = f264386u;
            h0.fa().f264351c = this.f264390h;
            this.f264394o = false;
        }
    }
}

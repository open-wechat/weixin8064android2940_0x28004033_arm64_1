package o3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes15.dex */
public class j extends t {

    /* renamed from: l0 */
    public s f316183l0;

    /* renamed from: j0 */
    public boolean f316181j0 = false;

    /* renamed from: k0 */
    public final n3.f f316182k0 = new n3.f();

    /* renamed from: m0 */
    public int f316184m0 = 0;

    /* renamed from: n0 */
    public int f316185n0 = 0;

    /* renamed from: o0 */
    public d[] f316186o0 = new d[4];

    /* renamed from: p0 */
    public d[] f316187p0 = new d[4];

    /* renamed from: q0 */
    public final List f316188q0 = new ArrayList();

    /* renamed from: r0 */
    public boolean f316189r0 = false;

    /* renamed from: s0 */
    public boolean f316190s0 = false;

    /* renamed from: t0 */
    public boolean f316191t0 = false;

    /* renamed from: u0 */
    public int f316192u0 = 0;

    /* renamed from: v0 */
    public int f316193v0 = 0;

    /* renamed from: w0 */
    public int f316194w0 = 7;

    /* renamed from: x0 */
    public boolean f316195x0 = false;

    /* renamed from: y0 */
    public boolean f316196y0 = false;

    /* renamed from: z0 */
    public boolean f316197z0 = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x03ef  */
    /* JADX WARN: Type inference failed for: r0v11, types: [o3.i] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [o3.i] */
    /* JADX WARN: Type inference failed for: r3v21 */
    @Override // o3.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A() {
        /*
            Method dump skipped, instructions count: 1237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.j.A():void");
    }

    public void B(i iVar, int i16) {
        if (i16 == 0) {
            int i17 = this.f316184m0 + 1;
            d[] dVarArr = this.f316187p0;
            if (i17 >= dVarArr.length) {
                this.f316187p0 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
            }
            d[] dVarArr2 = this.f316187p0;
            int i18 = this.f316184m0;
            dVarArr2[i18] = new d(iVar, 0, this.f316181j0);
            this.f316184m0 = i18 + 1;
            return;
        }
        if (i16 == 1) {
            int i19 = this.f316185n0 + 1;
            d[] dVarArr3 = this.f316186o0;
            if (i19 >= dVarArr3.length) {
                this.f316186o0 = (d[]) Arrays.copyOf(dVarArr3, dVarArr3.length * 2);
            }
            d[] dVarArr4 = this.f316186o0;
            int i26 = this.f316185n0;
            dVarArr4[i26] = new d(iVar, 1, this.f316181j0);
            this.f316185n0 = i26 + 1;
        }
    }

    public boolean C(n3.f fVar) {
        a(fVar);
        int size = this.f316238i0.size();
        for (int i16 = 0; i16 < size; i16++) {
            i iVar = (i) this.f316238i0.get(i16);
            boolean z16 = iVar instanceof j;
            h hVar = h.WRAP_CONTENT;
            if (z16) {
                h[] hVarArr = iVar.C;
                h hVar2 = hVarArr[0];
                h hVar3 = hVarArr[1];
                h hVar4 = h.FIXED;
                if (hVar2 == hVar) {
                    iVar.u(hVar4);
                }
                if (hVar3 == hVar) {
                    iVar.w(hVar4);
                }
                iVar.a(fVar);
                if (hVar2 == hVar) {
                    iVar.u(hVar2);
                }
                if (hVar3 == hVar) {
                    iVar.w(hVar3);
                }
            } else {
                h[] hVarArr2 = this.C;
                h hVar5 = hVarArr2[0];
                h hVar6 = h.MATCH_PARENT;
                if (hVar5 != hVar && iVar.C[0] == hVar6) {
                    g gVar = iVar.f316173s;
                    int i17 = gVar.f316136e;
                    int iL = l();
                    g gVar2 = iVar.f316175u;
                    int i18 = iL - gVar2.f316136e;
                    gVar.f316140i = fVar.j(gVar);
                    gVar2.f316140i = fVar.j(gVar2);
                    fVar.e(gVar.f316140i, i17);
                    fVar.e(gVar2.f316140i, i18);
                    iVar.f316147a = 2;
                    iVar.I = i17;
                    int i19 = i18 - i17;
                    iVar.E = i19;
                    int i26 = iVar.R;
                    if (i19 < i26) {
                        iVar.E = i26;
                    }
                }
                if (hVarArr2[1] != hVar && iVar.C[1] == hVar6) {
                    g gVar3 = iVar.f316174t;
                    int i27 = gVar3.f316136e;
                    int iH = h();
                    g gVar4 = iVar.f316176v;
                    int i28 = iH - gVar4.f316136e;
                    gVar3.f316140i = fVar.j(gVar3);
                    gVar4.f316140i = fVar.j(gVar4);
                    fVar.e(gVar3.f316140i, i27);
                    fVar.e(gVar4.f316140i, i28);
                    if (iVar.Q > 0 || iVar.Y == 8) {
                        g gVar5 = iVar.f316177w;
                        n3.j jVarJ = fVar.j(gVar5);
                        gVar5.f316140i = jVarJ;
                        fVar.e(jVarJ, iVar.Q + i27);
                    }
                    iVar.f316149b = 2;
                    iVar.f316146J = i27;
                    int i29 = i28 - i27;
                    iVar.F = i29;
                    int i36 = iVar.S;
                    if (i29 < i36) {
                        iVar.F = i36;
                    }
                }
                iVar.a(fVar);
            }
        }
        if (this.f316184m0 > 0) {
            c.a(this, fVar, 0);
        }
        if (this.f316185n0 > 0) {
            c.a(this, fVar, 1);
        }
        return true;
    }

    public boolean D(int i16) {
        return (this.f316194w0 & i16) == i16;
    }

    public void E() {
        o oVar = f(f.LEFT).f316132a;
        o oVar2 = f(f.TOP).f316132a;
        oVar.k(null, 0.0f);
        oVar2.k(null, 0.0f);
    }

    @Override // o3.i
    public void c(int i16) {
        super.c(i16);
        int size = this.f316238i0.size();
        for (int i17 = 0; i17 < size; i17++) {
            ((i) this.f316238i0.get(i17)).c(i16);
        }
    }

    @Override // o3.t, o3.i
    public void p() {
        this.f316182k0.q();
        ((ArrayList) this.f316188q0).clear();
        this.f316195x0 = false;
        super.p();
    }
}

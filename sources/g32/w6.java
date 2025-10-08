package g32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.al2;
import wq4.cx0;
import wq4.dx0;
import wq4.hj0;
import wq4.kd;
import wq4.rq0;

/* loaded from: classes.dex */
public final class w6 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final int f235787g;

    /* renamed from: h, reason: collision with root package name */
    public final List f235788h;

    /* renamed from: i, reason: collision with root package name */
    public final String f235789i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235790m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235791n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(int i16, List extStats, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(extStats, "extStats");
        this.f235787g = i16;
        this.f235788h = extStats;
        this.f235789i = "Finder.NetSceneReportScreenShot";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6681;
        cx0 cx0Var = new cx0();
        i4 i4Var = i4.f235504a;
        cx0Var.set(4, i4Var.a(6681));
        cx0Var.set(1, np2.c.f(al2Var));
        cx0Var.set(2, Integer.valueOf(i16));
        cx0Var.getList(3).addAll(extStats);
        rq0 rq0Var = (rq0) cx0Var.getCustom(4);
        ArrayList arrayList = new ArrayList(ph5.d0.q(extStats, 10));
        Iterator it = extStats.iterator();
        while (it.hasNext()) {
            arrayList.add(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(((hj0) it.next()).getLong(0))));
        }
        i4Var.h(rq0Var, arrayList, null);
        lVar.f66574a = cx0Var;
        dx0 dx0Var = new dx0();
        dx0Var.set(0, new kd());
        lVar.f66575b = dx0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderextstatsreport";
        this.f235790m = lVar.a();
        StringBuilder sb6 = new StringBuilder("");
        Iterator it5 = this.f235788h.iterator();
        while (it5.hasNext()) {
            sb6.append(ah0.v.t(((hj0) it5.next()).getLong(0)));
            sb6.append(",");
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f235789i, "NetSceneReportScreenShot start " + this.f235787g + ", " + ((Object) sb6), null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235789i, "onGYNetEnd " + i16 + ' ' + i17 + ' ' + i18 + ' ' + str + ' ', null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235791n;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235791n = u0Var;
        return dispatch(sVar, this.f235790m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6681;
    }
}

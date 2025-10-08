package g32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.cd2;
import wq4.cx0;
import wq4.dx0;
import wq4.hj0;
import wq4.kd;
import wq4.rq0;

/* loaded from: classes.dex */
public final class u4 extends qp2.u {

    /* renamed from: g */
    public final String f235738g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f235739h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f235740i;

    /* renamed from: m */
    public final cx0 f235741m;

    /* renamed from: n */
    public sp2.f f235742n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u4(al2 al2Var, int i16, hj0 extStats, String str) {
        this(al2Var, i16, ph5.c0.d(extStats), str);
        kotlin.jvm.internal.o.g(extStats, "extStats");
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235738g, "onGYNetEnd " + i16 + ' ' + i17 + ' ' + i18 + ' ' + str + ' ', null);
        if (i17 >= 4) {
            this.f235742n = sp2.f.f357890d;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235740i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235740i = u0Var;
        StringBuilder sb6 = new StringBuilder("doExtStatsReport actionType=");
        cx0 cx0Var = this.f235741m;
        sb6.append(cx0Var.getInteger(2));
        sb6.append(", scene=");
        rq0 rq0Var = (rq0) cx0Var.getCustom(4);
        sb6.append(rq0Var != null ? Integer.valueOf(rq0Var.getInteger(1)) : null);
        sb6.append(" extList=");
        LinkedList<hj0> list = cx0Var.getList(3);
        kotlin.jvm.internal.o.f(list, "getExtStats(...)");
        StringBuffer stringBuffer = new StringBuffer();
        for (hj0 hj0Var : list) {
            stringBuffer.append("[feedActionValue=" + hj0Var.getString(3) + " objectId=" + ah0.v.t(hj0Var.getLong(0)) + " func_msg_report_ext_info=" + hj0Var.getString(10) + "];");
        }
        String string = stringBuffer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j(this.f235738g, sb6.toString(), null);
        return dispatch(sVar, this.f235739h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6681;
    }

    @Override // qp2.u, sp2.j
    public sp2.f x() {
        return this.f235742n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(al2 al2Var, int i16, List extStats, String str) {
        rq0 rq0Var;
        LinkedList list;
        super(al2Var);
        kotlin.jvm.internal.o.g(extStats, "extStats");
        this.f235738g = "Finder.NetSceneExtStatsReport";
        this.f235742n = sp2.f.f357892f;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6681;
        cx0 cx0Var = new cx0();
        cx0Var.set(1, np2.c.f(al2Var));
        cx0Var.set(2, Integer.valueOf(i16));
        cx0Var.getList(3).addAll(extStats);
        i4 i4Var = i4.f235504a;
        cx0Var.set(4, i4Var.b(6681, al2Var));
        this.f235741m = cx0Var;
        rq0 rq0Var2 = (rq0) cx0Var.getCustom(4);
        ArrayList arrayList = new ArrayList(ph5.d0.q(extStats, 10));
        Iterator it = extStats.iterator();
        while (it.hasNext()) {
            arrayList.add(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(((hj0) it.next()).getLong(0))));
        }
        i4Var.h(rq0Var2, arrayList, al2Var);
        if (!(str == null || str.length() == 0) && (rq0Var = (rq0) this.f235741m.getCustom(4)) != null && (list = rq0Var.getList(7)) != null) {
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                ((cd2) it5.next()).set(1, str);
            }
        }
        lVar.f66574a = this.f235741m;
        dx0 dx0Var = new dx0();
        dx0Var.set(0, new kd());
        lVar.f66575b = dx0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderextstatsreport";
        this.f235739h = lVar.a();
    }
}

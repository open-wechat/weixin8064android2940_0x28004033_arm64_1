package g32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.al2;
import wq4.js2;
import wq4.kd;
import wq4.oh5;
import wq4.ps0;
import wq4.qs0;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class f extends qp2.j {

    /* renamed from: t */
    public final List f235447t;

    /* renamed from: u */
    public final ps0 f235448u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(List unreadList, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(unreadList, "unreadList");
        this.f235447t = unreadList;
        ps0 ps0Var = new ps0();
        this.f235448u = ps0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        i4 i4Var = i4.f235504a;
        ps0Var.set(1, i4Var.b(3980, al2Var));
        ps0Var.getList(2).addAll(unreadList);
        lVar.f66574a = ps0Var;
        rq0 rq0Var = (rq0) ps0Var.getCustom(1);
        ArrayList arrayList = new ArrayList(ph5.d0.q(unreadList, 10));
        Iterator it = unreadList.iterator();
        while (it.hasNext()) {
            arrayList.add(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(((js2) it.next()).getLong(0))));
        }
        i4Var.h(rq0Var, arrayList, null);
        qs0 qs0Var = new qs0();
        qs0Var.set(0, new kd());
        kd kdVar = (kd) qs0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = qs0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercollectunread";
        lVar.f66577d = 3980;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("unreadList=");
        List list = this.f235447t;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList2.add(ah0.v.t(((js2) it5.next()).getLong(0)));
        }
        sb6.append(arrayList2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiCollectUnreadItem", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        qs0 resp = (qs0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiCollectUnreadItem", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}

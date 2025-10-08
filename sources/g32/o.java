package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.hq0;
import wq4.iq0;
import wq4.kd;
import wq4.ni2;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class o extends qp2.o {

    /* renamed from: t, reason: collision with root package name */
    public int f235601t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j16, String nonceId, int i16, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        hq0 hq0Var = new hq0();
        i4 i4Var = i4.f235504a;
        hq0Var.set(1, i4Var.b(11856, al2Var));
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        hq0Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        hq0Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        hq0Var.set(10, i4Var.m());
        hq0Var.set(3, Long.valueOf(j16));
        hq0Var.set(7, nonceId);
        hq0Var.set(4, Integer.valueOf(i16));
        hq0Var.set(2, gVar);
        lVar.f66574a = hq0Var;
        iq0 iq0Var = new iq0();
        iq0Var.set(0, new kd());
        kd kdVar = (kd) iq0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = iq0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderauthorsingleflow";
        lVar.f66577d = 11856;
        k(lVar.a());
        fk2.p1.f230543a.m(1001, true);
        StringBuilder sb6 = new StringBuilder("init feeId:");
        sb6.append(ah0.v.t(j16));
        sb6.append(", displayTabType=");
        sb6.append(i16);
        sb6.append(", lastBuffer=");
        sb6.append(gVar != null);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderAuthorSingleFlow", sb6.toString(), null);
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        iq0 resp = (iq0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        com.tencent.mm.protobuf.f fVar = this.f66557f.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAuthorSingleFlowReq");
        rq0 rq0Var = (rq0) ((hq0) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        iq0 resp = (iq0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderAuthorSingleFlow", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " resp=" + resp, null);
        fk2.p1 p1Var = fk2.p1.f230543a;
        p1Var.m(1001, false);
        if (i16 != 0 || i17 != 0) {
            p1Var.w(1001, this.f338750n);
            return;
        }
        p1Var.h(1001, false);
        zi2.a aVar = zi2.a.f445003a;
        ni2 ni2Var = (ni2) resp.getCustom(5);
        LinkedList list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        aVar.b(ni2Var, list, 3688);
        p1Var.a(1001, resp.getList(1).size());
    }
}

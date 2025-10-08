package g32;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jo2;
import wq4.kd;
import wq4.oh5;
import wq4.uo2;
import wq4.vo2;

/* loaded from: classes2.dex */
public final class i3 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f235501t;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f235502u;

    /* renamed from: v, reason: collision with root package name */
    public final uo2 f235503v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(LinkedList feedIdList, com.tencent.mm.protobuf.g gVar) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(feedIdList, "feedIdList");
        this.f235501t = feedIdList;
        this.f235502u = gVar;
        uo2 uo2Var = new uo2();
        this.f235503v = uo2Var;
        uo2Var.set(2, gVar);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        uo2Var.set(3, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        uo2Var.set(4, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        uo2Var.set(5, i4.f235504a.m());
        LinkedList linkedList = new LinkedList();
        Iterator it = feedIdList.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) it.next();
            jo2 jo2Var = new jo2();
            jo2Var.set(0, Long.valueOf(finderObject.getId()));
            jo2Var.set(1, finderObject.getSessionBuffer());
            linkedList.add(jo2Var);
        }
        uo2Var.set(6, linkedList);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderStreamReRank", "initCommReqResp feedIds=" + ph5.n0.e0(this.f235501t, ";", null, null, 0, null, f3.f235452d, 30, null) + ", lastBuffer=" + this.f235502u, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = this.f235503v;
        vo2 vo2Var = new vo2();
        vo2Var.set(0, new kd());
        kd kdVar = (kd) vo2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = vo2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderstreamrerank";
        lVar.f66577d = 19525;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        vo2 resp = (vo2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("onCgiEnd: errType ");
        sb6.append(i16);
        sb6.append(", errCode ");
        sb6.append(i17);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(", requestFeedIds:");
        LinkedList list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        sb6.append(ph5.n0.e0(list, ";", null, null, 0, null, g3.f235465d, 30, null));
        sb6.append(" rerank_last_buffer:");
        sb6.append(resp.getByteString(2));
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderStreamReRank", sb6.toString(), null);
        if (i16 == 0 && i17 == 0) {
            ah0.v.T(0L, new h3(this, resp));
        }
    }
}

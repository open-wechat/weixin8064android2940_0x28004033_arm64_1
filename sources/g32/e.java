package g32;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.jz;
import wq4.kd;
import wq4.oh5;
import wq4.yr0;
import wq4.zr0;

/* loaded from: classes.dex */
public final class e extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final int f235426t;

    /* renamed from: u, reason: collision with root package name */
    public final List f235427u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i16, int i17, List feedIdList, com.tencent.mm.protobuf.g gVar) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(feedIdList, "feedIdList");
        this.f235426t = i17;
        this.f235427u = feedIdList;
        yr0 yr0Var = new yr0();
        yr0Var.set(1, gVar);
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(feedIdList);
        yr0Var.set(2, linkedList);
        yr0Var.set(8, Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("CgiCheckPrefetch", "initCommReqResp: checkType=" + i16 + ", tabType=" + i17 + ", feedIds=" + ph5.n0.e0(feedIdList, ";", null, null, 0, null, b.f235368d, 30, null) + ", lastBuffer=" + gVar, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        yr0Var.set(9, i4.f235504a.m());
        lVar.f66574a = yr0Var;
        zr0 zr0Var = new zr0();
        zr0Var.set(0, new kd());
        kd kdVar = (kd) zr0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zr0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercheckprefetch";
        lVar.f66577d = 6658;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        zr0 resp = (zr0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("CgiCheckPrefetch", "onCgiEnd: errType " + i16 + ", errCode " + i17 + ", errMsg " + str + ", tabType = " + this.f235426t + ", requestFeedIds:" + ph5.n0.e0(this.f235427u, ";", null, null, 0, null, null, 62, null), null);
        LinkedList list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getCheck_result(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((jz) obj).getLong(1) != 0) {
                arrayList.add(obj);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("CgiCheckPrefetch", "onCgiEnd: spamFeedSize = " + arrayList.size() + ", spamFeedIds = [" + ph5.n0.e0(arrayList, ";", null, null, 0, null, c.f235382d, 30, null) + ']', null);
        ah0.v.T(100L, new d(arrayList, this));
    }
}

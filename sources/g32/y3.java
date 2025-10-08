package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.kd;
import wq4.oh5;
import wq4.t01;
import wq4.u01;

/* loaded from: classes2.dex */
public final class y3 extends com.tencent.mm.modelbase.i {
    public y3(FinderItem feedObject, int i16, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2) {
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        t01 t01Var = new t01();
        t01Var.set(2, feedObject.field_username);
        t01Var.set(3, Integer.valueOf(i16));
        t01Var.set(4, gVar);
        t01Var.set(5, Long.valueOf(feedObject.field_id));
        t01Var.set(6, feedObject.getObjectNonceId());
        t01Var.set(7, gVar2);
        t01Var.set(1, i4.f235504a.a(3593));
        lVar.f66574a = t01Var;
        u01 u01Var = new u01();
        u01Var.set(0, new kd());
        kd kdVar = (kd) u01Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = u01Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfeedlikedlist";
        lVar.f66577d = 3593;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiGetFinderFeedLikedList init finderUsername=");
        sb6.append(feedObject.field_username);
        sb6.append(" scene=");
        sb6.append(i16);
        sb6.append(" lastBuffer=");
        sb6.append(gVar != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetFinderFeedLikedList", sb6.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetFinderFeedLikedList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " resp=" + ((u01) fVar) + " thread=" + Thread.currentThread(), null);
    }
}

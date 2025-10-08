package g32;

import java.util.LinkedList;
import java.util.UUID;
import wq4.bz1;
import wq4.cz1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class v1 extends rb2.y {

    /* renamed from: u, reason: collision with root package name */
    public final String f235753u;

    /* renamed from: v, reason: collision with root package name */
    public final u1 f235754v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(long j16, long j17, String anchorUsername, String str, com.tencent.mm.protobuf.g gVar, LinkedList stockIds, u1 callback, String noticeId) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        kotlin.jvm.internal.o.g(stockIds, "stockIds");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        this.f235753u = "Finder.CgiFinderLiveReceiveCoupon";
        this.f235754v = callback;
        bz1 bz1Var = new bz1();
        bz1Var.set(1, i4.f235504a.a(6219));
        bz1Var.set(3, Long.valueOf(j16));
        bz1Var.set(2, Long.valueOf(j17));
        bz1Var.set(5, anchorUsername);
        bz1Var.set(8, str);
        bz1Var.set(6, gVar);
        bz1Var.set(4, stockIds);
        bz1Var.set(7, UUID.randomUUID().toString());
        bz1Var.set(10, noticeId);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = bz1Var;
        cz1 cz1Var = new cz1();
        cz1Var.set(0, new kd());
        kd kdVar = (kd) cz1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = cz1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivereceivecoupon";
        lVar.f66577d = 6219;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveReceiveCoupon", "init " + bz1Var.getLong(3), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        cz1 resp = (cz1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235753u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        this.f235754v.a(i16, i17, str, resp);
    }
}

package g32;

import nt0.kc;
import wq4.kd;
import wq4.ml2;
import wq4.nl2;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class m2 extends qp2.j {

    /* renamed from: t */
    public final String f235550t;

    /* renamed from: u */
    public int f235551u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(String nickName, String eventName, String query, com.tencent.mm.protobuf.g gVar, String requestId) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(nickName, "nickName");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        this.f235550t = "CgiFinderSearchEvent";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ml2 ml2Var = new ml2();
        ml2Var.set(1, i4.f235504a.b(6241, this.f338750n));
        if (kotlin.jvm.internal.o.b(requestId, "")) {
            ml2Var.set(4, String.valueOf(kc.c()));
        } else {
            ml2Var.set(4, requestId);
        }
        if (query.length() > 0) {
            ml2Var.set(3, query);
        } else {
            ml2Var.set(5, nickName);
            ml2Var.set(6, eventName);
        }
        ml2Var.set(2, gVar);
        lVar.f66574a = ml2Var;
        nl2 nl2Var = new nl2();
        nl2Var.set(0, new kd());
        kd kdVar = (kd) nl2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = nl2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchevent";
        lVar.f66577d = 6241;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderSearchEvent", "nickName: " + nickName + ", eventName: " + eventName + ", query: " + query, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        nl2 resp = (nl2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235550t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }

    public /* synthetic */ m2(String str, String str2, String str3, com.tencent.mm.protobuf.g gVar, String str4, int i16, kotlin.jvm.internal.i iVar) {
        this(str, str2, (i16 & 4) != 0 ? "" : str3, (i16 & 8) != 0 ? null : gVar, (i16 & 16) != 0 ? "" : str4);
    }
}

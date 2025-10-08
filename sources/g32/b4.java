package g32;

import java.util.LinkedList;
import wq4.j31;
import wq4.k31;
import wq4.kd;
import wq4.oh5;
import wq4.wa2;

/* loaded from: classes7.dex */
public final class b4 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235375t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(String sessionId, Integer num, Integer num2, Integer num3, Long l16) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        this.f235375t = "Finder.CgiGetMsgSession";
        wa2 wa2Var = new wa2();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        com.tencent.mm.plugin.finder.service.m4 m4Var = com.tencent.mm.plugin.finder.service.m4.f118706a;
        String strH = m4Var.h(sessionId);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        String strF = m4Var.f(sessionId);
        if (com.tencent.mm.storage.d3.L3(strF)) {
            wa2Var.set(0, 1);
        } else if (com.tencent.mm.storage.d3.M3(strF)) {
            wa2Var.set(0, 3);
        } else {
            wa2Var.set(0, 2);
        }
        wa2Var.set(2, sessionId);
        wa2Var.set(1, strH);
        wa2Var.set(3, Integer.valueOf(num != null ? num.intValue() : 0));
        if (num2 != null) {
            wa2Var.set(4, Integer.valueOf(num2.intValue()));
        }
        if (num3 != null) {
            wa2Var.set(5, Integer.valueOf(num3.intValue()));
        }
        if (l16 != null) {
            wa2Var.set(6, Long.valueOf(l16.longValue()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSession", "CgiGetMsgSession, sourceType: " + wa2Var.getInteger(3) + ", userPageEnterType: " + wa2Var.getInteger(4) + ", lastCommentScene: " + wa2Var.getInteger(5), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        j31 j31Var = new j31();
        j31Var.set(1, i4.f235504a.a(6218));
        LinkedList linkedList = new LinkedList();
        linkedList.add(wa2Var);
        j31Var.set(2, linkedList);
        j31Var.set(4, k12.b.f285577e.A());
        lVar.f66574a = j31Var;
        k31 k31Var = new k31();
        k31Var.set(0, new kd());
        kd kdVar = (kd) k31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = k31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmsgsession";
        lVar.f66577d = 6218;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSession", "[CgiGetMsgSession] sessionId=".concat(sessionId), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        k31 resp = (k31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235375t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + ' ', null);
    }
}

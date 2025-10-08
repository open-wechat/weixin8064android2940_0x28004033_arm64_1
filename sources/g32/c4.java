package g32;

import wq4.h31;
import wq4.i31;
import wq4.kd;
import wq4.oh5;
import wq4.xa2;

/* loaded from: classes7.dex */
public final class c4 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public static com.tencent.mm.protobuf.g f235392t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(int i16, String username, Integer num) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        h31 h31Var = new h31();
        h31Var.set(3, i4.f235504a.a(3828));
        h31Var.set(1, Integer.valueOf(i16));
        h31Var.set(2, username);
        h31Var.set(9, Boolean.TRUE);
        h31Var.set(11, f235392t);
        h31Var.set(12, A(h31Var.getInteger(1)));
        h31Var.set(8, Integer.valueOf(num != null ? num.intValue() : 0));
        lVar.f66574a = h31Var;
        i31 i31Var = new i31();
        i31Var.set(0, new kd());
        kd kdVar = (kd) i31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmsgsessionid";
        lVar.f66577d = 3828;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSessionId", "[CgiGetMsgSessionId] scene=" + i16 + " username=" + username, null);
    }

    public final String A(int i16) {
        if (i16 == 1) {
            return k12.b.f285577e.A();
        }
        if (i16 == 2) {
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.d(strS);
            return strS;
        }
        if (i16 != 3) {
            String strS2 = nt0.w1.s();
            kotlin.jvm.internal.o.d(strS2);
            return strS2;
        }
        String strL = nt0.w1.l();
        kotlin.jvm.internal.o.d(strL);
        return strL;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        i31 resp = (i31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" session_id=");
        xa2 xa2Var = (xa2) resp.getCustom(4);
        sb6.append(xa2Var != null ? xa2Var.getString(1) : null);
        sb6.append(" enable_action=");
        xa2 xa2Var2 = (xa2) resp.getCustom(4);
        sb6.append(xa2Var2 != null ? Integer.valueOf(xa2Var2.getInteger(3)) : null);
        sb6.append(" disable_sendmsg_need_follow ");
        xa2 xa2Var3 = (xa2) resp.getCustom(4);
        sb6.append(xa2Var3 != null ? Boolean.valueOf(xa2Var3.getBoolean(6)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSessionId", sb6.toString(), null);
        f235392t = null;
        if (i16 == 0 && i17 == 0) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(i16);
        sb7.append(',');
        sb7.append(i17);
        g0Var.c(20492, 5L, sb7.toString());
        g0Var.B(1473L, 5L, 1L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(int i16, String username, String toLotteryId, long j16, Integer num) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(toLotteryId, "toLotteryId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        h31 h31Var = new h31();
        h31Var.set(3, i4.f235504a.a(3828));
        h31Var.set(1, Integer.valueOf(i16));
        h31Var.set(2, username);
        h31Var.set(7, toLotteryId);
        h31Var.set(5, Long.valueOf(j16));
        h31Var.set(8, Integer.valueOf(num != null ? num.intValue() : 1));
        h31Var.set(9, Boolean.TRUE);
        h31Var.set(11, f235392t);
        h31Var.set(12, A(h31Var.getInteger(1)));
        lVar.f66574a = h31Var;
        i31 i31Var = new i31();
        i31Var.set(0, new kd());
        kd kdVar = (kd) i31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmsgsessionid";
        lVar.f66577d = 3828;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSessionId", "[CgiGetMsgSessionId] scene=" + i16 + " username=" + username, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(int i16, String username, long j16, long j17, Integer num) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        h31 h31Var = new h31();
        h31Var.set(3, i4.f235504a.a(3828));
        h31Var.set(1, Integer.valueOf(i16));
        h31Var.set(5, Long.valueOf(j16));
        h31Var.set(8, Integer.valueOf(num != null ? num.intValue() : 4));
        h31Var.set(6, Long.valueOf(j17));
        h31Var.set(2, username);
        h31Var.set(9, Boolean.TRUE);
        h31Var.set(11, f235392t);
        h31Var.set(12, A(h31Var.getInteger(1)));
        lVar.f66574a = h31Var;
        i31 i31Var = new i31();
        i31Var.set(0, new kd());
        kd kdVar = (kd) i31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmsgsessionid";
        lVar.f66577d = 3828;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSessionId", "[CgiGetMsgSessionId] scene=" + i16 + " username=" + username + " objectId=" + j16 + " commentId=" + j17, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(int i16, String username, long j16, int i17) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        h31 h31Var = new h31();
        h31Var.set(3, i4.f235504a.a(3828));
        h31Var.set(1, Integer.valueOf(i16));
        h31Var.set(5, Long.valueOf(j16));
        h31Var.set(8, Integer.valueOf(i17));
        h31Var.set(2, username);
        h31Var.set(9, Boolean.TRUE);
        h31Var.set(11, f235392t);
        h31Var.set(12, A(h31Var.getInteger(1)));
        lVar.f66574a = h31Var;
        i31 i31Var = new i31();
        i31Var.set(0, new kd());
        kd kdVar = (kd) i31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmsgsessionid";
        lVar.f66577d = 3828;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSessionId", "[CgiGetMsgSessionId] scene=" + i16 + " username=" + username + " objectId=" + j16, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(String fansId) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(fansId, "fansId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        h31 h31Var = new h31();
        h31Var.set(3, i4.f235504a.a(3828));
        h31Var.set(1, 1);
        h31Var.set(4, fansId);
        h31Var.set(8, 3);
        h31Var.set(9, Boolean.TRUE);
        h31Var.set(11, f235392t);
        h31Var.set(12, A(h31Var.getInteger(1)));
        lVar.f66574a = h31Var;
        i31 i31Var = new i31();
        i31Var.set(0, new kd());
        kd kdVar = (kd) i31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmsgsessionid";
        lVar.f66577d = 3828;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSessionId", "[CgiGetMsgSessionId] fansId=".concat(fansId), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(String username, byte[] listenBypassBuffer) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(listenBypassBuffer, "listenBypassBuffer");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        h31 h31Var = new h31();
        h31Var.set(3, i4.f235504a.a(3828));
        h31Var.set(2, username);
        h31Var.set(8, 14);
        h31Var.set(1, 1);
        h31Var.set(12, A(h31Var.getInteger(1)));
        h31Var.set(14, ah0.b0.h(listenBypassBuffer));
        h31Var.set(9, Boolean.TRUE);
        lVar.f66574a = h31Var;
        i31 i31Var = new i31();
        i31Var.set(0, new kd());
        kd kdVar = (kd) i31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmsgsessionid";
        lVar.f66577d = 3828;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetMsgSessionId", "[CgiGetMsgSessionId] with listenBuffer, username=".concat(username), null);
    }
}

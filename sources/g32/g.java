package g32;

import wq4.kd;
import wq4.wv0;
import wq4.xv0;

/* loaded from: classes7.dex */
public final class g extends com.tencent.mm.modelbase.i {
    public g(String username, String msgSessionId) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(msgSessionId, "msgSessionId");
        wv0 wv0Var = new wv0();
        wv0Var.set(1, i4.f235504a.a(18657));
        wv0Var.set(2, username);
        wv0Var.set(3, msgSessionId);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = wv0Var;
        xv0 xv0Var = new xv0();
        xv0Var.set(0, new kd());
        lVar.f66575b = xv0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderdelpersonalmsg";
        lVar.f66577d = 18657;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.CgiDelPrivateMsg", "CgiDelPrivateMsg init username = " + username + ", sessionId = " + msgSessionId, null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.CgiDelPrivateMsg", "CgiDelPrivateMsg back, errType: " + i16 + ", errCode: " + i17, null);
    }
}

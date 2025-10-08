package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ma3;
import wq4.na3;

/* loaded from: classes4.dex */
public class w extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, o60.t {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322979d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322980e;

    /* renamed from: f */
    public final String f322981f;

    public w(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ma3();
        lVar.f66575b = new na3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getopenimchatroomqrcode";
        lVar.f66577d = q51.o1.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322980e = oVarA;
        this.f322981f = str;
        ((ma3) oVarA.f66620a.f66594a).f404800d = str;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMChatroomQRCode", "get roomname:%s", str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322979d = u0Var;
        return dispatch(sVar, this.f322980e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return q51.o1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMChatroomQRCode", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, roomname:%s", Integer.valueOf(i17), Integer.valueOf(i18), str, this.f322981f);
        com.tencent.mm.modelbase.u0 u0Var = this.f322979d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}

package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.mg5;
import wq4.ng5;

/* loaded from: classes2.dex */
public class d0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322855d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322856e;

    /* renamed from: f, reason: collision with root package name */
    public final String f322857f;

    public d0(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mg5();
        lVar.f66575b = new ng5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/revokeopenimchatroomqrcode";
        lVar.f66577d = j61.u0.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322856e = oVarA;
        this.f322857f = str;
        mg5 mg5Var = (mg5) oVarA.f66620a.f66594a;
        mg5Var.f404891d = str;
        mg5Var.f404892e = str2;
        m2.j("MicroMsg.Openim.NetSceneRevokeOpenIMChatRoomQRCode", "get roomname:%s, qrcode:%s", str, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322855d = u0Var;
        return dispatch(sVar, this.f322856e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return j61.u0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Openim.NetSceneRevokeOpenIMChatRoomQRCode", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, roomname:%s", Integer.valueOf(i17), Integer.valueOf(i18), str, this.f322857f);
        com.tencent.mm.modelbase.u0 u0Var = this.f322855d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}

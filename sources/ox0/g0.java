package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.do4;
import wq4.ld4;
import wq4.md4;

/* loaded from: classes2.dex */
public class g0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, o60.w {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f322876d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f322877e;

    /* renamed from: f */
    public final String f322878f;

    public g0(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        this.f322878f = str2;
        ld4 ld4Var = new ld4();
        ld4Var.f403972d = str;
        do4 do4Var = new do4();
        ld4Var.f403973e = do4Var;
        do4Var.f397473d = str2;
        lVar.f66574a = ld4Var;
        lVar.f66575b = new md4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/modopenimchatroomowner";
        lVar.f66577d = 811;
        this.f322876d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322877e = u0Var;
        return dispatch(sVar, this.f322876d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 811;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.s("MicroMsg.NetSceneTransferOpenImChatRoomOwner", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f322877e.onSceneEnd(i17, i18, str, this);
    }
}

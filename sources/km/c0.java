package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.ic;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hb6;
import wq4.ib6;

/* loaded from: classes2.dex */
public class c0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f291353d;

    /* renamed from: e */
    public u0 f291354e;

    /* renamed from: f */
    public final String f291355f;

    public c0(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        this.f291355f = str2;
        hb6 hb6Var = new hb6();
        hb6Var.f400719d = str;
        hb6Var.f400720e = str2;
        lVar.f66574a = hb6Var;
        lVar.f66575b = new ib6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/transferchatroomowner";
        lVar.f66577d = ic.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f291353d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291354e = u0Var;
        return dispatch(sVar, this.f291353d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return ic.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.s("MicroMsg.NetSceneTransferChatRoomOwner", "errType = " + i17 + " errCode " + i18 + " errMsg " + str, null);
        this.f291354e.onSceneEnd(i17, i18, str, this);
    }
}

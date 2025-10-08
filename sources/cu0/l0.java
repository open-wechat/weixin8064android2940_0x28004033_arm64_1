package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.m63;
import wq4.n63;

/* loaded from: classes2.dex */
public class l0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f206059d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f206060e;

    public l0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new m63();
        lVar.f66575b = new n63();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/getfavbizchatlist";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.finder.c.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206060e = oVarA;
        ((m63) oVarA.f66620a.f66594a).f404698d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206059d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneGetFavBizChatList", "do scene", null);
        return dispatch(sVar, this.f206060e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.finder.c.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206059d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}

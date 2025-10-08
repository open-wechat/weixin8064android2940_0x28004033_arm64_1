package om1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.webview.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.m33;
import wq4.n33;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f320845d;

    /* renamed from: e */
    public u0 f320846e;

    /* renamed from: f */
    public String f320847f;

    /* renamed from: g */
    public String f320848g = "";

    public b(double d16, double d17, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new m33();
        lVar.f66575b = new n33();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/card/getcardshomepage";
        lVar.f66577d = w.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f320845d = oVarA;
        m33 m33Var = (m33) oVarA.f66620a.f66594a;
        m33Var.f404626d = d16;
        m33Var.f404627e = d17;
        m33Var.f404628f = str;
        m33Var.f404629g = (String) j1.u().d().m(y2.USERINFO_CARD_REDOT_BUFF_STRING_SYNC, "");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f320846e = u0Var;
        return dispatch(sVar, this.f320845d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return w.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetCardsHomePageLayout", "onGYNetEnd, cmdType = %d, errType = %d, errCode = %d", Integer.valueOf(w.CTRL_INDEX), Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            n33 n33Var = (n33) this.f320845d.f66621b.f66604a;
            this.f320847f = n33Var.f405344d;
            this.f320848g = n33Var.f405345e;
        }
        this.f320846e.onSceneEnd(i17, i18, str, this);
    }
}

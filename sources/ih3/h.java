package ih3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.storage.m;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.model.t;
import wq4.m46;
import wq4.n46;
import x61.a1;

/* loaded from: classes8.dex */
public class h extends d1 implements t {

    /* renamed from: d */
    public u0 f270094d;

    /* renamed from: e */
    public final o f270095e;

    /* renamed from: f */
    public PayInfo f270096f;

    /* renamed from: g */
    public final String f270097g;

    public h(String str, String str2, String str3, String str4) {
        l lVar = new l();
        lVar.f66574a = new m46();
        lVar.f66575b = new n46();
        lVar.f66576c = "/cgi-bin/micromsg-bin/submitpayproductbuyinfo";
        lVar.f66577d = m.CTRL_INDEX;
        lVar.f66578e = a1.CTRL_INDEX;
        lVar.f66579f = 1000000230;
        o oVarA = lVar.a();
        this.f270095e = oVarA;
        m46 m46Var = (m46) oVarA.f66620a.f66594a;
        this.f270097g = str;
        m46Var.f404664f = str;
        m46Var.f404662d = str2;
        m46Var.f404663e = str3;
        m46Var.f404665g = str4;
        m46Var.f404666h = sf4.f.b().c(str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f270094d = u0Var;
        return dispatch(sVar, this.f270095e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return m.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        PayInfo payInfo = new PayInfo();
        this.f270096f = payInfo;
        n46 n46Var = (n46) ((o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            String str2 = n46Var.f405379d;
            payInfo.f181656o = this.f270097g;
            payInfo.f181657p = n46Var.f405380e;
            payInfo.f181654m = str2;
        }
        if (i18 == 0) {
            i18 = n46Var.f405381f;
        }
        if (x8.K0(str)) {
            str = n46Var.f405382g;
        }
        this.f270096f.getClass();
        this.f270096f.f181661t = str != null ? str : "";
        this.f270094d.onSceneEnd(i17, i18, str, this);
    }
}

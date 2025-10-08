package ve4;

import com.tencent.mm.plugin.appbrand.jsapi.auth.f2;

/* loaded from: classes10.dex */
public class a extends j {
    @Override // ve4.j, com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return f2.CTRL_INDEX;
    }

    @Override // ve4.j, com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/sns_aa_verifyreg";
    }
}

package re4;

import com.tencent.mm.plugin.appbrand.jsapi.wb;

/* loaded from: classes10.dex */
public class e extends b {
    @Override // re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return wb.CTRL_INDEX;
    }

    @Override // re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/sns_ff_authen";
    }
}

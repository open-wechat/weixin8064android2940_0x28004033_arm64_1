package re4;

import com.tencent.nativecrash.NativeCrash;

/* loaded from: classes10.dex */
public class d extends b {
    @Override // re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return NativeCrash.DEFAULT_SHORT_FLAGS;
    }

    @Override // re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/dc_authen";
    }
}

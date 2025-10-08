package com.tencent.mm.wallet_core.tenpay.model;

import com.tencent.mm.plugin.appbrand.jsapi.audio.i0;

/* loaded from: classes10.dex */
public class h extends i {
    @Override // com.tencent.mm.wallet_core.tenpay.model.i, com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return i0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.i, com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/offlinequeryorder";
    }
}

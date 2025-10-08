package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.ndk.CertUtil;

/* loaded from: classes10.dex */
public class f implements CertUtil.EventListener {
    public f(g gVar) {
    }

    @Override // com.tenpay.ndk.CertUtil.EventListener
    public String getUniqueID() {
        String strG = vn.w0.g(false);
        return x8.K0(strG) ? vn.w0.k() : strG;
    }

    @Override // com.tenpay.ndk.CertUtil.EventListener
    public void onEvent(int i16, String str) {
        m2.j("MicroMsg.CertUtilWx", "code ret: %s %s", Integer.valueOf(i16), str);
    }
}

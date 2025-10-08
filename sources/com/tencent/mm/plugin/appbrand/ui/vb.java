package com.tencent.mm.plugin.appbrand.ui;

import wq4.f27;

/* loaded from: classes4.dex */
public class vb implements com.tencent.mm.modelbase.h3 {
    public vb(AppBrandVoIPDeviceListAuthorizeUI appBrandVoIPDeviceListAuthorizeUI) {
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandVoIPDeviceListAuthorizeUI", "WxaModVoipDeviceAuthResp errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            if (((f27) oVar.f66621b.f66604a) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandVoIPDeviceListAuthorizeUI", "WxaModVoipDeviceAuthResp failed, response is null!", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandVoIPDeviceListAuthorizeUI", "WxaModVoipDeviceAuthResp success", null);
            }
        }
        return 0;
    }
}

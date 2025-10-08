package com.tencent.mm.plugin.appbrand.ui;

import java.util.LinkedList;
import wq4.t17;

/* loaded from: classes4.dex */
public class p0 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84682d;

    public p0(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84682d = appBrandAuthorizeUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "WxaGetVoipDeviceListResp errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            t17 t17Var = (t17) oVar.f66621b.f66604a;
            if (t17Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "WxaGetVoipDeviceListResp failed, response is null!", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "WxaGetVoipDeviceListResp success device_list size:%d", Integer.valueOf(t17Var.f410408d.size()));
                LinkedList linkedList = t17Var.f410408d;
                if (linkedList != null && linkedList.size() > 0) {
                    this.f84682d.runOnUiThread(new o0(this, t17Var));
                }
            }
        }
        return 0;
    }
}

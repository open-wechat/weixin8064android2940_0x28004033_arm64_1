package com.tencent.mm.plugin.appbrand.ui;

import java.util.HashMap;
import java.util.LinkedList;
import wq4.ij6;
import wq4.k37;
import wq4.zz6;

/* loaded from: classes4.dex */
public class l implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84606d;

    public l(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84606d = appBrandAuthorizeUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84606d;
        if (i16 != 0 || i17 != 0) {
            String[] strArr = AppBrandAuthorizeUI.Y;
            appBrandAuthorizeUI.getClass();
            appBrandAuthorizeUI.runOnUiThread(new u(appBrandAuthorizeUI, false));
            return 0;
        }
        zz6 zz6Var = (zz6) oVar.f66621b.f66604a;
        if (zz6Var == null) {
            String[] strArr2 = AppBrandAuthorizeUI.Y;
            appBrandAuthorizeUI.getClass();
            appBrandAuthorizeUI.runOnUiThread(new u(appBrandAuthorizeUI, false));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "WxaAppGetAuthInfoReq failed, response is null!", null);
        } else {
            ij6 ij6Var = zz6Var.f416530d;
            int i18 = ij6Var.f401653d;
            String str2 = ij6Var.f401654e;
            if (i18 == 0) {
                LinkedList linkedList = zz6Var.f416531e;
                appBrandAuthorizeUI.f84079e = linkedList;
                appBrandAuthorizeUI.E = AppBrandAuthorizeUI.S6(linkedList);
                appBrandAuthorizeUI.K = AppBrandAuthorizeUI.R6(linkedList);
                k37 k37Var = zz6Var.f416532f;
                appBrandAuthorizeUI.f84080f = k37Var;
                tc1.n0 n0Var = tc1.n0.f363535a;
                String str3 = appBrandAuthorizeUI.f84081g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.UserInfoRevokeRepository", "injectCachedUsageInfo, appId: " + str3, null);
                if (str3 != null && k37Var != null) {
                    ((HashMap) tc1.n0.f363536b).put(str3, k37Var);
                }
            } else {
                String[] strArr3 = AppBrandAuthorizeUI.Y;
                appBrandAuthorizeUI.getClass();
                appBrandAuthorizeUI.runOnUiThread(new u(appBrandAuthorizeUI, false));
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "WxaAppGetAuthInfoReq error %s", str2);
            }
        }
        appBrandAuthorizeUI.L = true;
        AppBrandAuthorizeUI.M6(appBrandAuthorizeUI, appBrandAuthorizeUI.f84079e, appBrandAuthorizeUI.N, appBrandAuthorizeUI.f84080f);
        return 0;
    }
}

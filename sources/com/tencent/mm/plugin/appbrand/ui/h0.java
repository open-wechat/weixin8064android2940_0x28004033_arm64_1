package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h0 implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ int f84527d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandAuthorizeUI f84528e;

    public h0(AppBrandAuthorizeUI appBrandAuthorizeUI, int i16) {
        this.f84528e = appBrandAuthorizeUI;
        this.f84527d = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        int i18;
        int intExtra;
        if (i16 == 1 && i17 == -1 && intent != null && intent.hasExtra("key_result_state") && (intExtra = intent.getIntExtra("key_result_state", (i18 = this.f84527d))) != i18) {
            AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84528e;
            appBrandAuthorizeUI.f84097z = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickLocationPreference, change location state to:%s", Integer.valueOf(intExtra));
            AppBrandAuthorizeUI.P6(appBrandAuthorizeUI, intExtra);
            if (intExtra == 2) {
                appBrandAuthorizeUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "report click location background auth state", null);
                com.tencent.mm.plugin.appbrand.backgroundrunning.v.a(appBrandAuthorizeUI.f84081g, appBrandAuthorizeUI.f84082h, System.currentTimeMillis(), 3, "", 0);
            }
            ArrayList arrayList = new ArrayList(2);
            arrayList.add("scope.userLocation");
            arrayList.add("scope.userLocationBackground");
            appBrandAuthorizeUI.c7(arrayList, new g0(this, intExtra));
        }
    }
}

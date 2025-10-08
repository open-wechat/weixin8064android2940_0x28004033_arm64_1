package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k0 implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f84591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84592e;

    public k0(AppBrandAuthorizeUI appBrandAuthorizeUI, int i16) {
        this.f84592e = appBrandAuthorizeUI;
        this.f84591d = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        int i18;
        int intExtra;
        if (i16 == 5 && i17 == -1 && intent != null && intent.hasExtra("key_result_state") && (intExtra = intent.getIntExtra("key_result_state", (i18 = this.f84591d))) != i18) {
            AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84592e;
            appBrandAuthorizeUI.f84097z = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickLocationPreference, change location state to:%s", Integer.valueOf(intExtra));
            AppBrandAuthorizeUI.Q6(appBrandAuthorizeUI, intExtra);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add("scope.userFuzzyLocation");
            appBrandAuthorizeUI.c7(arrayList, new j0(this, intExtra));
        }
    }
}

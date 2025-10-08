package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes4.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f85005d;

    public u(AppBrandAuthorizeUI appBrandAuthorizeUI, boolean z16) {
        this.f85005d = appBrandAuthorizeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f85005d;
        Preference preference = new Preference(appBrandAuthorizeUI);
        preference.f186195v = false;
        preference.J("preference_key_tip");
        preference.G = R.layout.f44107ec;
        preference.S(appBrandAuthorizeUI.getString(R.string.f46018jc, appBrandAuthorizeUI.f84084m.f73077f));
        ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).w("preference_key_tip");
        ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(preference, -1);
        ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).notifyDataSetChanged();
    }
}

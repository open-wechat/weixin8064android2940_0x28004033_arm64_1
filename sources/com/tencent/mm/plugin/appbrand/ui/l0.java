package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class l0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84607d;

    public l0(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84607d = appBrandAuthorizeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws JSONException {
        String[] strArr = AppBrandAuthorizeUI.Y;
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84607d;
        appBrandAuthorizeUI.d7();
        appBrandAuthorizeUI.finish();
        return false;
    }
}

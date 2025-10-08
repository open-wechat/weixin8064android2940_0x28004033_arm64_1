package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public class e0 implements wt0.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84442d;

    public e0(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84442d = appBrandAuthorizeUI;
    }

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) {
        return com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, is4.a.b(this.f84442d.getContext(), 4), false, null);
    }

    @Override // wt0.i0
    public String key() {
        return "setting_wxa_user_profile_icon";
    }
}

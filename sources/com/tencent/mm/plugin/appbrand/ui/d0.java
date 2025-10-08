package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Bitmap;
import com.tencent.mm.ui.base.preference.IconPreference;

/* loaded from: classes13.dex */
public class d0 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IconPreference f84420d;

    public d0(AppBrandAuthorizeUI appBrandAuthorizeUI, IconPreference iconPreference) {
        this.f84420d = iconPreference;
    }

    @Override // wt0.u
    public void b() {
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return null;
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        com.tencent.mm.sdk.platformtools.x3.h(new c0(this, bitmap));
    }
}

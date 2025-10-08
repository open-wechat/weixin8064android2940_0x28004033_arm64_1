package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class s0 implements wt0.u {

    /* renamed from: d */
    public final /* synthetic */ AppBrandMenuHeader f81979d;

    public s0(AppBrandMenuHeader appBrandMenuHeader) {
        this.f81979d = appBrandMenuHeader;
    }

    @Override // wt0.u
    public void b() {
        wt0.o0 o0Var = AppBrandMenuHeader.G;
        AppBrandMenuHeader appBrandMenuHeader = this.f81979d;
        appBrandMenuHeader.a(true);
        appBrandMenuHeader.f81297h.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.a2e));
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
        wt0.o0 o0Var = AppBrandMenuHeader.G;
        AppBrandMenuHeader appBrandMenuHeader = this.f81979d;
        appBrandMenuHeader.a(false);
        appBrandMenuHeader.f81298i.setImageBitmap(bitmap);
    }
}

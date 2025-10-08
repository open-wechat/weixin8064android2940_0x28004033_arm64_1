package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.app.h9;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes4.dex */
public class k0 extends bv4.w implements t1 {

    /* renamed from: d, reason: collision with root package name */
    public b0 f72431d;

    public final b0 aa() {
        if (rg0.j1.a()) {
            requireAccountInitialized();
        }
        return this.f72431d;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.t1
    public boolean e(String str) {
        if (aa() == null) {
            return false;
        }
        return aa().e(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.t1
    public AppBrandBackgroundFetchDataTokenParcel get(String str) {
        AppBrandBackgroundFetchDataTokenParcel appBrandBackgroundFetchDataTokenParcel;
        if (aa() == null || (appBrandBackgroundFetchDataTokenParcel = aa().get(str)) == null) {
            return null;
        }
        return appBrandBackgroundFetchDataTokenParcel;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        this.f72431d = (b0) h9.Ma(b0.class);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        this.f72431d = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.t1
    public boolean x2(String str, String str2) {
        if (aa() == null) {
            return false;
        }
        return str2.isEmpty() ? aa().e(str) : aa().x2(str, str2);
    }
}

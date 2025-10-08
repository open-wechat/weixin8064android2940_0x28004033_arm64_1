package com.tencent.mm.plugin.appbrand.ui;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes6.dex */
public class i5 implements tw4.a1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandLauncherUI f84553a;

    public i5(j5 j5Var, AppBrandLauncherUI appBrandLauncherUI) {
        this.f84553a = appBrandLauncherUI;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        String str;
        String str2;
        if (TextUtils.isEmpty(charSequence)) {
            return false;
        }
        String string = charSequence.toString();
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((string == null ? "" : string).endsWith("@app")) {
            str2 = string;
            str = null;
        } else {
            str = string;
            str2 = null;
        }
        appBrandStatObject.f82713f = 1001;
        ((com.tencent.mm.plugin.appbrand.launching.a) com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a).b(this.f84553a, str2, str, null, 0, 0, appBrandStatObject, null, null);
        return true;
    }
}

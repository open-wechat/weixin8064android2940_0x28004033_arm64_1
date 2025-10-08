package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public class j7 implements com.tencent.mm.plugin.appbrand.widget.recent.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h7 f81689a;

    public j7(h7 h7Var) {
        this.f81689a = h7Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.h0
    public boolean a(View view, com.tencent.mm.plugin.appbrand.widget.recent.x xVar, float f16, float f17) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.h0
    public boolean b(View view, com.tencent.mm.plugin.appbrand.widget.recent.x xVar, float f16, float f17) {
        com.tencent.mm.sdk.platformtools.x3.i(new i7(this), 100L);
        if (xVar.f86807b != 1) {
            return false;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0.CTRL_INDEX;
        h7 h7Var = this.f81689a;
        appBrandStatObject.f82714g = h7Var.getAppId();
        com.tencent.mm.plugin.appbrand.launching.precondition.x xVar2 = com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a;
        Context f139119d = h7Var.getF139119d();
        LocalUsageInfo localUsageInfo = xVar.f86806a;
        ((com.tencent.mm.plugin.appbrand.launching.a) xVar2).b(f139119d, localUsageInfo.f71954d, null, null, localUsageInfo.f71956f, -1, appBrandStatObject, null, null);
        return true;
    }
}

package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;

/* loaded from: classes8.dex */
public class b2 implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MenuAppBrandRecentView f86670a;

    public b2(MenuAppBrandRecentView menuAppBrandRecentView) {
        this.f86670a = menuAppBrandRecentView;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.h0
    public boolean a(View view, x xVar, float f16, float f17) {
        h0 h0Var = this.f86670a.f86663m2;
        if (h0Var != null) {
            return h0Var.a(view, xVar, f16, f17);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.h0
    public boolean b(View view, x xVar, float f16, float f17) {
        MenuAppBrandRecentView menuAppBrandRecentView = this.f86670a;
        h0 h0Var = menuAppBrandRecentView.f86663m2;
        if (h0Var != null ? h0Var.b(view, xVar, f16, f17) : false) {
            return true;
        }
        if (xVar.f86807b != 2) {
            AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
            appBrandStatObject.f82713f = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0.CTRL_INDEX;
            b5 b5Var = (b5) bv4.n0.c(b5.class);
            Context context = menuAppBrandRecentView.getContext();
            LocalUsageInfo localUsageInfo = xVar.f86806a;
            ((oc) b5Var).Fa(context, localUsageInfo.f71954d, null, localUsageInfo.f71956f, -1, null, appBrandStatObject);
        }
        return false;
    }
}

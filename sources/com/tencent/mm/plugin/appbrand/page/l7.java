package com.tencent.mm.plugin.appbrand.page;

import android.app.Activity;
import android.widget.PopupWindow;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskContainer;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskView;

/* loaded from: classes8.dex */
public class l7 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81737d;

    public l7(h7 h7Var) {
        this.f81737d = h7Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        h7 h7Var = this.f81737d;
        h7Var.K1 = false;
        Activity activityL0 = h7Var.L0();
        if (activityL0 != null && activityL0.getWindow() != null) {
            activityL0.getWindow().clearFlags(1024);
        }
        AppBrandTaskView appBrandTaskView = h7Var.J1;
        int i16 = h7Var.L1;
        AppBrandTaskContainer appBrandTaskContainer = (AppBrandTaskContainer) appBrandTaskView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "close appId:%s, reason:%d", appBrandTaskContainer.f86643t, Integer.valueOf(i16));
        com.tencent.mm.plugin.appbrand.report.s0.e(appBrandTaskContainer.f86643t, appBrandTaskContainer.f86644u, 64, appBrandTaskContainer.f86642s, com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
        com.tencent.mm.plugin.appbrand.widget.recent.b1.a(appBrandTaskContainer.f86643t, appBrandTaskContainer.f86642s, 7, "" + (System.currentTimeMillis() - appBrandTaskContainer.f86645v), "" + i16, "");
    }
}

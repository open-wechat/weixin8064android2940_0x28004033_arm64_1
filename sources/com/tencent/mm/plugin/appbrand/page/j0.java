package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f81670e;

    public j0(AppBrandMenuHeader appBrandMenuHeader, h7 h7Var, com.tencent.mm.plugin.appbrand.k6 k6Var) {
        this.f81669d = h7Var;
        this.f81670e = k6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f3 f3Var = this.f81669d.P1;
        if (f3Var != null) {
            f3Var.d();
        }
        AppBrandSysConfigWC appBrandSysConfigWCI0 = this.f81669d.T1().i0();
        h21.f5 f5Var = new h21.f5();
        f5Var.f258179a = appBrandSysConfigWCI0.f258267e;
        f5Var.f258188j = 3;
        h7 h7Var = this.f81669d;
        f5Var.f258189k = h7Var.L == null ? "" : h7Var.e1();
        f5Var.f258186h = appBrandSysConfigWCI0.f258277r.f71036d;
        f5Var.f258185g = appBrandSysConfigWCI0.f258277r.pkgVersion;
        AppBrandProfileUI.M6(this.f81669d.getF139119d(), this.f81670e.a0().f28810x, 12, "", false, f5Var.a(), null, ActivityStarterIpcDelegate.a(this.f81669d.getF139119d()));
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

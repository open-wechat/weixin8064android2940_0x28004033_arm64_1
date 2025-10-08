package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes6.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f84427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(AppBrandDebugUI appBrandDebugUI) {
        super(1);
        this.f84427d = appBrandDebugUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = !it.h();
        int i16 = com.tencent.mm.plugin.appbrand.appcache.f8.f71145a;
        if (z16 != com.tencent.mm.sdk.platformtools.r4.H("__appbrand_comm_lib__prefs").getBoolean("disable_develop_lib", false)) {
            com.tencent.mm.sdk.platformtools.r4.H("__appbrand_comm_lib__prefs").putBoolean("disable_develop_lib", z16);
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198335s = "\u91cd\u542f\u5fae\u4fe1\u4f7f\u5185\u7f6e\u57fa\u7840\u5e93\u66f4\u6539\u751f\u6548";
            aVar.f198338v = "\u91cd\u542f";
            AppBrandDebugUI appBrandDebugUI = this.f84427d;
            aVar.E = new c3(appBrandDebugUI);
            aVar.f198339w = c05.b.a(appBrandDebugUI).getString(R.string.f46319sg);
            aVar.A = false;
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(appBrandDebugUI, R.style.f50314wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
        }
        return oh5.f0.f319900a;
    }
}

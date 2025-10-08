package nc1;

import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.aj5;

/* loaded from: classes8.dex */
public class i0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309830d;

    public i0(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309830d = appBrandIDCardUI;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandIDCardUI appBrandIDCardUI = this.f309830d;
        aj5 aj5Var = appBrandIDCardUI.f84313p.f415503w.f400700i;
        if (aj5Var == null) {
            m2.e("MicroMsg.AppBrandIDCardUI", "scope_wording is null", null);
        } else {
            String str = aj5Var.f394835e;
            boolean z16 = x8.f182599a;
            String str2 = str == null ? "" : str;
            String str3 = aj5Var.f394834d;
            String str4 = str3 == null ? "" : str3;
            int measuredHeight = appBrandIDCardUI.f84323z.f441325d.getMeasuredHeight();
            wd1.c0 c0Var = appBrandIDCardUI.f84322y;
            if (c0Var != null) {
                c0Var.b(new z31.u(c0Var, str2, str4, appBrandIDCardUI.getContext(), measuredHeight, measuredHeight, new d0(appBrandIDCardUI)));
            }
        }
        return null;
    }
}

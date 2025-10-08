package nc1;

import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ob;

/* loaded from: classes8.dex */
public class j0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309837d;

    public j0(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309837d = appBrandIDCardUI;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandIDCardUI appBrandIDCardUI = this.f309837d;
        ob obVar = appBrandIDCardUI.f84313p.f415503w.f400701m;
        if (obVar == null) {
            m2.e("MicroMsg.AppBrandIDCardUI", "authorize_wording is null", null);
        } else {
            String str = obVar.f406403f;
            boolean z16 = x8.f182599a;
            String str2 = str == null ? "" : str;
            String str3 = obVar.f406402e;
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

package nc1;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import wq4.e46;
import wq4.f46;

/* loaded from: classes8.dex */
public class n implements com.tencent.mm.plugin.appbrand.jsapi.pay.j {

    /* renamed from: a */
    public final /* synthetic */ c0 f309851a;

    public n(c0 c0Var) {
        this.f309851a = c0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.j
    public void a(boolean z16, String str) {
        PhoneItem phoneItem;
        c0 c0Var = this.f309851a;
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14943, c0Var.f309813a.f84306f, 4, c0Var.f309813a.f84313p.f415499s);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new e46();
            lVar.f66575b = new f46();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/userdata/submitauthorizeuserid";
            lVar.f66577d = 1721;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            e46 e46Var = (e46) oVarA.f66620a.f66594a;
            AppBrandIDCardUI appBrandIDCardUI = c0Var.f309813a;
            e46Var.f397917d = appBrandIDCardUI.f84306f;
            e46Var.f397918e = appBrandIDCardUI.f84315r;
            e46Var.f397919f = str;
            e46Var.f397920g = appBrandIDCardUI.f84313p.f415499s;
            int i16 = appBrandIDCardUI.f84320w;
            if ((i16 == 1 || i16 == 2) && (phoneItem = appBrandIDCardUI.B) != null && !phoneItem.f82309n) {
                String str2 = phoneItem.f82302d;
                if (str2 == null) {
                    str2 = "";
                }
                e46Var.f397921h = str2;
            }
            r3 r3Var = appBrandIDCardUI.A;
            if (r3Var != null && !r3Var.isShowing()) {
                c0Var.f309813a.A.show();
            }
            ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).da(oVarA, new m(this, str), c0Var.f309813a.theCreate());
        } else {
            AppBrandIDCardUI appBrandIDCardUI2 = c0Var.f309813a;
            int i17 = appBrandIDCardUI2.f84320w;
            if (i17 == 1 || i17 == 2) {
                appBrandIDCardUI2.setResult(0);
                c0Var.f309813a.finish();
            }
        }
        m2.j("MicroMsg.AppBrandIDCardUI", "verifyOk:%b", Boolean.valueOf(z16));
    }
}

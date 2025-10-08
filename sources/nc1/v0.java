package nc1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardVerifyPwdFrag;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.mb;
import wq4.vk6;
import wq4.wk6;

/* loaded from: classes8.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandIDCardVerifyPwdFrag f309876d;

    public v0(AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag) {
        this.f309876d = appBrandIDCardVerifyPwdFrag;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PhoneItem phoneItem;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.AppBrandIDCardVerifyPwdFrag", "verify sms click", null);
        AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag = this.f309876d;
        m0 m0Var = appBrandIDCardVerifyPwdFrag.f84324d;
        if (m0Var != null) {
            String string = appBrandIDCardVerifyPwdFrag.f84334q.getText().toString();
            mb mbVar = appBrandIDCardVerifyPwdFrag.f84326f;
            c0 c0Var = (c0) m0Var;
            c0Var.getClass();
            if (x8.K0(string)) {
                m2.e("MicroMsg.AppBrandIDCardUI", "verifyCode is null, err, return", null);
            } else {
                m2.j("MicroMsg.AppBrandIDCardUI", "verifySms", null);
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = new vk6();
                lVar.f66575b = new wk6();
                lVar.f66576c = "/cgi-bin/mmbiz-bin/userdata/verifysmscode";
                lVar.f66577d = 1721;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                vk6 vk6Var = (vk6) oVarA.f66620a.f66594a;
                AppBrandIDCardUI appBrandIDCardUI = c0Var.f309813a;
                vk6Var.f412596d = appBrandIDCardUI.f84306f;
                vk6Var.f412597e = appBrandIDCardUI.f84315r;
                vk6Var.f412598f = appBrandIDCardUI.f84317t;
                vk6Var.f412599g = mbVar.f404823d;
                vk6Var.f412600h = appBrandIDCardUI.f84313p.f415499s;
                vk6Var.f412601i = string;
                vk6Var.f412602m = appBrandIDCardUI.f84318u;
                vk6Var.f412603n = mbVar.f404825f;
                int i16 = appBrandIDCardUI.f84320w;
                if ((i16 == 1 || i16 == 2) && (phoneItem = appBrandIDCardUI.B) != null && !phoneItem.f82309n) {
                    String str = phoneItem.f82302d;
                    if (str == null) {
                        str = "";
                    }
                    vk6Var.f412604o = str;
                }
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).da(oVarA, new p(c0Var), appBrandIDCardUI.theCreate());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

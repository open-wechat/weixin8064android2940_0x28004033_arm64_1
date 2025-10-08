package nc1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardVerifyPwdFrag;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.cn5;
import wq4.dn5;
import wq4.mb;

/* loaded from: classes8.dex */
public class r0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f309868d;

    public r0(t0 t0Var) {
        this.f309868d = t0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        PhoneItem phoneItem;
        t0 t0Var = this.f309868d;
        t0Var.f309872d.f84334q.a();
        m2.j("MicroMsg.AppBrandIDCardVerifyPwdFrag", "sendSms click", null);
        AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag = t0Var.f309872d;
        m0 m0Var = appBrandIDCardVerifyPwdFrag.f84324d;
        if (m0Var != null) {
            mb mbVar = appBrandIDCardVerifyPwdFrag.f84326f;
            c0 c0Var = (c0) m0Var;
            c0Var.getClass();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            AppBrandIDCardUI appBrandIDCardUI = c0Var.f309813a;
            g0Var.c(14943, appBrandIDCardUI.f84306f, 7, appBrandIDCardUI.f84313p.f415499s);
            m2.j("MicroMsg.AppBrandIDCardUI", "sendSms", null);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new cn5();
            lVar.f66575b = new dn5();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/userdata/sendsms";
            lVar.f66577d = 1762;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            cn5 cn5Var = (cn5) oVarA.f66620a.f66594a;
            cn5Var.f396592d = appBrandIDCardUI.f84306f;
            cn5Var.f396593e = appBrandIDCardUI.f84315r;
            cn5Var.f396594f = appBrandIDCardUI.f84317t;
            cn5Var.f396595g = mbVar.f404823d;
            cn5Var.f396597i = mbVar.f404825f;
            cn5Var.f396596h = appBrandIDCardUI.f84313p.f415499s;
            int i17 = appBrandIDCardUI.f84320w;
            if ((i17 == 1 || i17 == 2) && (phoneItem = appBrandIDCardUI.B) != null && !phoneItem.f82309n) {
                String str = phoneItem.f82302d;
                if (str == null) {
                    str = "";
                }
                cn5Var.f396598m = str;
            }
            ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).da(oVarA, new o(c0Var), appBrandIDCardUI.theCreate());
        }
    }
}

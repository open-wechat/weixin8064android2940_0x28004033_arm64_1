package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.gb5;
import wq4.hb5;

/* loaded from: classes9.dex */
public class rd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegAffiliateAccountUI f69803d;

    public rd(RegAffiliateAccountUI regAffiliateAccountUI) {
        this.f69803d = regAffiliateAccountUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        RegAffiliateAccountUI regAffiliateAccountUI = this.f69803d;
        g0Var.c(23530, regAffiliateAccountUI.f69252r, vn.w0.k(), 0, 2, 1006, 10601, null, Integer.valueOf(regAffiliateAccountUI.f69250p));
        String string = regAffiliateAccountUI.f69244g.getText().toString();
        String string2 = regAffiliateAccountUI.f69245h.getText().toString();
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            z16 = false;
        } else {
            if (!string.equals(string2)) {
                regAffiliateAccountUI.L6(c01.a.TwoPasswordsNotMatch);
            } else if (string.length() > 16) {
                regAffiliateAccountUI.L6(c01.a.BeyondMaximumLength);
            } else if (com.tencent.mm.sdk.platformtools.x8.A0(string)) {
                tw4.e1.i(regAffiliateAccountUI, R.string.hw2, R.string.hwx);
            } else if (com.tencent.mm.sdk.platformtools.x8.Z0(string)) {
                regAffiliateAccountUI.hideVKB();
                z16 = true;
            } else if (string.length() < 8 || string.length() >= 16) {
                regAffiliateAccountUI.L6(c01.a.NotReachMinimumLength);
            } else {
                regAffiliateAccountUI.L6(c01.a.DisallowShortNumericPassword);
            }
            z16 = false;
        }
        if (z16) {
            regAffiliateAccountUI.getClass();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 6413;
            lVar.f66576c = "/cgi-bin/micromsg-bin/regaffiliatedacct";
            gb5 gb5Var = new gb5();
            gb5Var.f399756d = regAffiliateAccountUI.f69253s;
            gb5Var.f399761i = "CN";
            gb5Var.f399757e = com.tencent.mm.sdk.platformtools.z2.a(regAffiliateAccountUI.f69244g.getText().toString().trim());
            String str = regAffiliateAccountUI.f69254t;
            gb5Var.f399758f = str == null ? 0 : 1;
            gb5Var.f399759g = str;
            gb5Var.f399760h = regAffiliateAccountUI.f69255u;
            gb5Var.f399762m = regAffiliateAccountUI.f69251q;
            gb5Var.f399764o = regAffiliateAccountUI.f69250p;
            lVar.f66574a = gb5Var;
            lVar.f66575b = new hb5();
            regAffiliateAccountUI.f69249o = tw4.e1.P(regAffiliateAccountUI.getContext(), regAffiliateAccountUI.getString(R.string.yv), regAffiliateAccountUI.getString(R.string.zq), true, true, null);
            com.tencent.mm.modelbase.c3.d(lVar.a(), new ud(regAffiliateAccountUI, gb5Var), false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

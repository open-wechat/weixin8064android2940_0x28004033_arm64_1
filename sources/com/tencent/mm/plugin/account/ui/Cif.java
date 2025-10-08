package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import java.util.ArrayList;

/* renamed from: com.tencent.mm.plugin.account.ui.if, reason: invalid class name */
/* loaded from: classes.dex */
public class Cif implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSetPwdUI f69619d;

    public Cif(RegByMobileSetPwdUI regByMobileSetPwdUI) {
        this.f69619d = regByMobileSetPwdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dr.g0 g0Var = (dr.g0) bv4.n0.c(dr.g0.class);
        hf hfVar = new hf(this);
        cr.b0 b0Var = (cr.b0) g0Var;
        b0Var.getClass();
        String str = (String) rg0.j1.u().d().l(6, null);
        boolean zU = nt0.w1.u();
        RegByMobileSetPwdUI regByMobileSetPwdUI = this.f69619d;
        if (zU && !com.tencent.mm.sdk.platformtools.x8.K0(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("AffiliatedAcctForgetPwdUrl"))) {
            c01.b.c(regByMobileSetPwdUI, ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("AffiliatedAcctForgetPwdUrl"), 0, true);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SetPwdServiceSetPwdService", "has not bind mobile", null);
            Intent intent = new Intent(regByMobileSetPwdUI, (Class<?>) BindMContactUI.class);
            intent.putExtra("bind_scene", 4);
            intent.putExtra("bind_scene", 4);
            tw4.e1.B(regByMobileSetPwdUI, regByMobileSetPwdUI.getString(R.string.f48607hx4), "", regByMobileSetPwdUI.getString(R.string.ail), regByMobileSetPwdUI.getString(R.string.f46319sg), true, new cr.o(b0Var, regByMobileSetPwdUI, intent, hfVar), new cr.p(b0Var, hfVar));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SetPwdServiceSetPwdService", "has bind mobile", null);
            tw4.e1.B(regByMobileSetPwdUI, regByMobileSetPwdUI.getString(R.string.f48605hx2, str), "", regByMobileSetPwdUI.getString(R.string.f46523ya), regByMobileSetPwdUI.getString(R.string.f46319sg), true, new cr.r(b0Var, regByMobileSetPwdUI, str, hfVar), new cr.s(b0Var, hfVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

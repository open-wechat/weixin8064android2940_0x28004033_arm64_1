package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163192d;

    /* renamed from: e */
    public final /* synthetic */ String f163193e;

    public p(AuthorizationDetailUI authorizationDetailUI, String str) {
        this.f163192d = authorizationDetailUI;
        this.f163193e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ma5.g gVarS;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/AuthorizationDetailUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AuthorizationDetailUI authorizationDetailUI = this.f163192d;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(authorizationDetailUI, "", authorizationDetailUI.getContext().getString(R.string.ggd), true, false, null);
        int i16 = AuthorizationDetailUI.f162896u;
        AuthorizationDetailUI authorizationDetailUI2 = this.f163192d;
        ((TextView) authorizationDetailUI2.findViewById(R.id.dhj)).setVisibility(8);
        String str = this.f163193e;
        if (str != null) {
            tn0.e eVar = (tn0.e) authorizationDetailUI2.K6().x(tn0.e.class);
            int i17 = eVar.f365977d;
            String str2 = eVar.f365976c;
            if (str2 == null) {
                str2 = "";
            }
            ma5.g gVarJ = new m44.z0(str, i17, str2, authorizationDetailUI2.L6()).j();
            gVarJ.m(authorizationDetailUI2);
            gVarS = gVarJ.s(new o(r3VarP, eVar, authorizationDetailUI2));
        } else {
            gVarS = null;
        }
        if (gVarS == null) {
            r3VarP.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/AuthorizationDetailUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

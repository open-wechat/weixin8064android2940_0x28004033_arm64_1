package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RemittanceBaseUI f148443d;

    public i1(RemittanceBaseUI remittanceBaseUI) {
        this.f148443d = remittanceBaseUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBaseUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RemittanceBaseUI remittanceBaseUI = this.f148443d;
        remittanceBaseUI.hideTenpayKB();
        int i16 = RemittanceBaseUI.C1;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(12689, 9, 1);
        int i17 = remittanceBaseUI.f147820n;
        if (i17 == 1 || i17 == 6) {
            String string = remittanceBaseUI.getString(R.string.hyd);
            String string2 = remittanceBaseUI.getString(R.string.hz8);
            g0Var.c(14074, 1);
            str = string;
            str2 = string2;
        } else {
            String string3 = remittanceBaseUI.getString(R.string.hyc);
            String string4 = remittanceBaseUI.getString(R.string.hyh);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            str = string3;
            str2 = string4;
        }
        xf4.l.b(remittanceBaseUI, str, remittanceBaseUI.I, str2, false, 20, new d1(this), new f1(this));
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBaseUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

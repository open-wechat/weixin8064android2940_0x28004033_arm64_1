package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallAcitivityUI f134509d;

    public q(IPCallAcitivityUI iPCallAcitivityUI) {
        this.f134509d = iPCallAcitivityUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallAcitivityUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallAcitivityUI iPCallAcitivityUI = this.f134509d;
        if (iPCallAcitivityUI.f134064n.f18721e == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallAcitivityUI", "click activity, go to IPCallPackageUI", null);
            Intent intent = new Intent();
            intent.setClass(iPCallAcitivityUI.getContext(), IPCallShareCouponUI.class);
            IPCallAcitivityUI iPCallAcitivityUI2 = this.f134509d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(iPCallAcitivityUI2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAcitivityUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            iPCallAcitivityUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(iPCallAcitivityUI2, "com/tencent/mm/plugin/ipcall/ui/IPCallAcitivityUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            Intent intent2 = new Intent();
            intent2.setClass(iPCallAcitivityUI.getContext(), IPCallPackageUI.class);
            IPCallAcitivityUI iPCallAcitivityUI3 = this.f134509d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            ie0.a.d(iPCallAcitivityUI3, arrayList3.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAcitivityUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            iPCallAcitivityUI3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(iPCallAcitivityUI3, "com/tencent/mm/plugin/ipcall/ui/IPCallAcitivityUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        iPCallAcitivityUI.f134063m = true;
        iPCallAcitivityUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallAcitivityUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class z2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallPackageUI f134619d;

    public z2(IPCallPackageUI iPCallPackageUI) {
        this.f134619d = iPCallPackageUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        IPCallPackageUI iPCallPackageUI = this.f134619d;
        zy2.e eVar = iPCallPackageUI.f134178o;
        eVar.f448212h++;
        eVar.b();
        Intent intent = new Intent();
        intent.setClass(iPCallPackageUI.getContext(), IPCallRechargeUI.class);
        IPCallPackageUI iPCallPackageUI2 = this.f134619d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(iPCallPackageUI2, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallPackageUI$4", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        iPCallPackageUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(iPCallPackageUI2, "com/tencent/mm/plugin/ipcall/ui/IPCallPackageUI$4", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        iPCallPackageUI.finish();
    }
}

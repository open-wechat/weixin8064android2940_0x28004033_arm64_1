package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.ms6;

/* loaded from: classes7.dex */
public class d3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f134305d;

    public d3(f3 f3Var) {
        this.f134305d = f3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallPackageUI$PackageAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        f3 f3Var = this.f134305d;
        ms6 ms6Var = (ms6) f3Var.getItem(iIntValue);
        if (ms6Var == null || x8.K0(ms6Var.f405134m)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallPackageUI", "buyBtnClick: proToBuy is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallPackageUI$PackageAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        f3Var.f134351e.f134178o.d();
        IPCallPackageUI iPCallPackageUI = f3Var.f134351e;
        zy2.e eVar = iPCallPackageUI.f134178o;
        eVar.f448207c++;
        eVar.f448211g = ms6Var.f405134m;
        tw4.e1.B(iPCallPackageUI, iPCallPackageUI.getString(R.string.g5p, ms6Var.f405129e, ms6Var.f405128d), f3Var.f134351e.getString(R.string.g5q), f3Var.f134351e.getString(R.string.g5n), f3Var.f134351e.getString(R.string.g5o), false, new b3(this, ms6Var), new c3(this));
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallPackageUI$PackageAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

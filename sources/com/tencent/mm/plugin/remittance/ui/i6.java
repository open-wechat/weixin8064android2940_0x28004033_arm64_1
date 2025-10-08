package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i6 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fDynamicCodeUI f148447d;

    public i6(RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI) {
        this.f148447d = remittanceF2fDynamicCodeUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceF2fDynamicCodeUI$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = RemittanceF2fDynamicCodeUI.f148078J;
        RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = this.f148447d;
        remittanceF2fDynamicCodeUI.getClass();
        y45.j0 j0Var = new y45.j0(remittanceF2fDynamicCodeUI.getContext(), 1, false);
        j0Var.f198461i = new j6(remittanceF2fDynamicCodeUI);
        j0Var.f198469q = new k6(remittanceF2fDynamicCodeUI);
        j0Var.u();
        j0Var.f198453d = new l6(remittanceF2fDynamicCodeUI);
        ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/RemittanceF2fDynamicCodeUI$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}

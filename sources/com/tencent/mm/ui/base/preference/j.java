package com.tencent.mm.ui.base.preference;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class j implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ DialogPreference f186242d;

    public j(DialogPreference dialogPreference) {
        this.f186242d = dialogPreference;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/preference/DialogPreference$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        DialogPreference dialogPreference = this.f186242d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = dialogPreference.N;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        i iVar = dialogPreference.K;
        String str = (String) iVar.f186238g[i16];
        iVar.f186239h = str;
        k kVar = dialogPreference.M;
        if (kVar != null) {
            kVar.a(true);
        }
        q0 q0Var = dialogPreference.L;
        if (q0Var != null) {
            q0Var.a(dialogPreference, iVar.f186239h);
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/preference/DialogPreference$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}

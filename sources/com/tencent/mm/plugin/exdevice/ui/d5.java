package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f93882d;

    public d5(i5 i5Var) {
        this.f93882d = i5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceRankAdapter", "hy: user clicked on the content", null);
        int iIntValue = ((Integer) view.getTag()).intValue();
        i5 i5Var = this.f93882d;
        e7 e7Var = (e7) i5Var.f93960e.get(iIntValue);
        ((ExdeviceRankInfoUI) i5Var.f93964i).O6(e7Var.f93902a.field_username);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

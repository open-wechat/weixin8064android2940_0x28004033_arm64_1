package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f93900d;

    public e5(i5 i5Var) {
        this.f93900d = i5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i5 i5Var = this.f93900d;
        ((ExdeviceRankInfoUI) i5Var.f93964i).O6(i5Var.f93962g);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f93911d;

    public f5(i5 i5Var) {
        this.f93911d = i5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExdeviceRankInfoUI exdeviceRankInfoUI = (ExdeviceRankInfoUI) this.f93911d.f93964i;
        exdeviceRankInfoUI.getClass();
        m14.g.a(31);
        exdeviceRankInfoUI.R6();
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f93983d;

    public j4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f93983d = exdeviceProfileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ExdeviceProfileUI.N;
        ExdeviceProfileUI exdeviceProfileUI = this.f93983d;
        exdeviceProfileUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) exdeviceProfileUI.getContext(), 1, false);
        i1Var.f198461i = new z4(exdeviceProfileUI);
        i1Var.f198469q = exdeviceProfileUI.G;
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

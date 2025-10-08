package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f93919d;

    public g4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f93919d = exdeviceProfileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m14.g.a(18);
        tv1.g.c(this.f93919d);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

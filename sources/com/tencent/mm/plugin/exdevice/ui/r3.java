package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class r3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileAffectedUserView f94095d;

    public r3(ExdeviceProfileAffectedUserView exdeviceProfileAffectedUserView) {
        this.f94095d = exdeviceProfileAffectedUserView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileAffectedUserView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f94095d.f93755e.performClick();
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileAffectedUserView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

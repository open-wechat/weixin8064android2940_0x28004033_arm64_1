package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class t6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94135d;

    public t6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94135d = exdeviceRankInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tv1.g.c(this.f94135d);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

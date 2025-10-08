package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.c06;

/* loaded from: classes7.dex */
public final class l7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c06 f94013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SportHistoryUI f94014e;

    public l7(c06 c06Var, SportHistoryUI sportHistoryUI) {
        this.f94013d = c06Var;
        this.f94014e = sportHistoryUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/SportHistoryUI$HistoryItemConvert$onBindViewHolder$2$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.appbrand.service.z4 z4Var = (com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class);
        c06 c06Var = this.f94013d;
        ((h21.m3) z4Var).ga(c06Var.f396036d, new k7(this.f94014e, c06Var));
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/SportHistoryUI$HistoryItemConvert$onBindViewHolder$2$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

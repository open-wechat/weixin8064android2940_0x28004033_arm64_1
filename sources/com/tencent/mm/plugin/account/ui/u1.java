package com.tencent.mm.plugin.account.ui;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class u1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GateWayMobileUI f69853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CheckBox f69854e;

    public u1(GateWayMobileUI gateWayMobileUI, CheckBox checkBox) {
        this.f69853d = gateWayMobileUI;
        this.f69854e = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/GateWayMobileUI$showConfirmSheet$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GateWayMobileUI gateWayMobileUI = this.f69853d;
        boolean z16 = !gateWayMobileUI.f69037i;
        gateWayMobileUI.f69037i = z16;
        this.f69854e.setChecked(z16);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/GateWayMobileUI$showConfirmSheet$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

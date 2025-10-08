package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class yd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69978d;

    public yd(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69978d = regByMobileRegAIOUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69978d;
        intent.putExtra("country_name", regByMobileRegAIOUI.f69264o);
        intent.putExtra("couttry_code", regByMobileRegAIOUI.f69265p);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.l(intent, regByMobileRegAIOUI, 100);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

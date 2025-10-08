package com.tencent.mm.plugin.recharge.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f146036d;

    public y0(RechargeUI rechargeUI) {
        this.f146036d = rechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        RechargeUI rechargeUI = this.f146036d;
        intent.putExtra("rawUrl", rechargeUI.E);
        oq4.l.j(rechargeUI, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

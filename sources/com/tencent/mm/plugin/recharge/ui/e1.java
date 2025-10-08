package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f145938d;

    public e1(RechargeUI rechargeUI) {
        this.f145938d = rechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RechargeUI rechargeUI = this.f145938d;
        rechargeUI.f145915r.getFocus();
        if (rechargeUI.f145915r.getInputRecord().f270052d == 2) {
            rechargeUI.f145915r.setInput(null);
        }
        if (x8.K0(rechargeUI.f145915r.getText().toString())) {
            rechargeUI.f145915r.f145870g.showDropDown();
        }
        rechargeUI.showVKB();
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

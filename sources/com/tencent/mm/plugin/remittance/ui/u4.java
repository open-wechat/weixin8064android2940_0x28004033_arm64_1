package com.tencent.mm.plugin.remittance.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class u4 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148667d;

    public u4(RemittanceDetailUI remittanceDetailUI) {
        this.f148667d = remittanceDetailUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI$34", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        RemittanceDetailUI remittanceDetailUI = this.f148667d;
        if (remittanceDetailUI.f148032c2 == null) {
            remittanceDetailUI.f148032c2 = new o55.r(remittanceDetailUI.getContext());
        }
        RemittanceDetailUI remittanceDetailUI2 = this.f148667d;
        remittanceDetailUI2.f148032c2.h(view, remittanceDetailUI2, remittanceDetailUI2.f148039g2, remittanceDetailUI2.f148033d2, remittanceDetailUI2.f148035e2);
        remittanceDetailUI.f148037f2 = view.getId();
        ie0.a.i(true, this, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI$34", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}

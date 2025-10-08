package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class y9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Button f161735d;

    public y9(z9 z9Var, Button button) {
        this.f161735d = button;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f161735d.performClick();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7$1");
    }
}

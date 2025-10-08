package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class ov implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f160157d;

    public ov(SnsUserUI snsUserUI) {
        this.f160157d = snsUserUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUserUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsUserUI snsUserUI = this.f160157d;
        com.tencent.mm.plugin.sns.model.d6 d6VarR6 = SnsUserUI.R6(snsUserUI);
        ((lv) SnsUserUI.M6(snsUserUI)).getType();
        String strL6 = SnsUserUI.L6(snsUserUI);
        boolean zO6 = SnsUserUI.O6(snsUserUI);
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        Long l16 = snsUserUI.F;
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        d6VarR6.g(2, strL6, 0, zO6, l16.longValue(), SnsUserUI.Q6(snsUserUI));
        SnsUserUI.S6(snsUserUI, 0);
        SnsUserUI.N6(snsUserUI);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsUserUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$7");
    }
}

package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class al implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsNotInterestUI f158016d;

    public al(SnsNotInterestUI snsNotInterestUI) {
        this.f158016d = snsNotInterestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsNotInterestUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String[] strArr = SnsNotInterestUI.f157515w;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        SnsNotInterestUI snsNotInterestUI = this.f158016d;
        LinearLayout linearLayout = snsNotInterestUI.f157524n;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        linearLayout.requestFocus();
        snsNotInterestUI.hideVKB();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsNotInterestUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI$2");
    }
}

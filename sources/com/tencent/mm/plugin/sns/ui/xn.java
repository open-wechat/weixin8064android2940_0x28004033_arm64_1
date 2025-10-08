package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class xn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSightUploadSayFooter f161692d;

    public xn(SnsSightUploadSayFooter snsSightUploadSayFooter) {
        this.f161692d = snsSightUploadSayFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSightUploadSayFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsSightUploadSayFooter snsSightUploadSayFooter = this.f161692d;
        if (snsSightUploadSayFooter.getVisibility() == 8) {
            snsSightUploadSayFooter.setVisibility(0);
        }
        SnsMethodCalculate.markStartTimeMs("isSmilePanelVisble", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        boolean z16 = snsSightUploadSayFooter.f157609o.getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("isSmilePanelVisble", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            SnsMethodCalculate.markStartTimeMs("hideSmileyPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            snsSightUploadSayFooter.f157609o.h();
            snsSightUploadSayFooter.f157609o.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("hideSmileyPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsSightUploadSayFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$1");
    }
}

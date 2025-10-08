package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class ao implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSightUploadSayFooter f158031d;

    public ao(SnsSightUploadSayFooter snsSightUploadSayFooter) {
        this.f158031d = snsSightUploadSayFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSightUploadSayFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsSightUploadSayFooter.f157607t;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SnsSightUploadSayFooter snsSightUploadSayFooter = this.f158031d;
        snsSightUploadSayFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("toggleSmileyPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        int visibility = snsSightUploadSayFooter.f157609o.getVisibility();
        MMActivity mMActivity = snsSightUploadSayFooter.f157608n;
        if (visibility == 8) {
            mMActivity.hideVKB();
            SnsMethodCalculate.markStartTimeMs(d51.i.NAME, "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            snsSightUploadSayFooter.f157609o.i();
            snsSightUploadSayFooter.f157609o.setVisibility(0);
            SnsMethodCalculate.markEndTimeMs(d51.i.NAME, "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            snsSightUploadSayFooter.f157610p.requestFocus();
            snsSightUploadSayFooter.f157611q.setImageResource(R.raw.sight_icon_keyboard);
        } else {
            snsSightUploadSayFooter.f157610p.requestFocus();
            SnsMethodCalculate.markStartTimeMs("hideSmileyPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            snsSightUploadSayFooter.f157609o.h();
            snsSightUploadSayFooter.f157609o.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("hideSmileyPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            mMActivity.showVKB();
            snsSightUploadSayFooter.f157611q.setImageResource(R.raw.sight_icon_emoji);
        }
        SnsMethodCalculate.markEndTimeMs("toggleSmileyPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsSightUploadSayFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$4");
    }
}

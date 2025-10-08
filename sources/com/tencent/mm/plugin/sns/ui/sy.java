package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class sy implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VideoAdPlayerUI f160628d;

    public sy(VideoAdPlayerUI videoAdPlayerUI) {
        this.f160628d = videoAdPlayerUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String[] strArr;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/VideoAdPlayerUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = VideoAdPlayerUI.U;
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        VideoAdPlayerUI videoAdPlayerUI = this.f160628d;
        boolean z16 = videoAdPlayerUI.H;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            strArr = videoAdPlayerUI.S;
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            strArr = videoAdPlayerUI.R;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        }
        tw4.e1.g(videoAdPlayerUI, null, strArr, null, new ry(this));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/VideoAdPlayerUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$3");
    }
}

package uu3;

import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.v4;

/* loaded from: classes4.dex */
public final class f1 implements v4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f375786d;

    public f1(m2 m2Var) {
        this.f375786d = m2Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.v4
    public void a(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("updateButtonState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$fillLivingViewInfo$1");
        this.f375786d.Z(z16, z17);
        SnsMethodCalculate.markEndTimeMs("updateButtonState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$fillLivingViewInfo$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.v4
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("updateButtonText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$fillLivingViewInfo$1");
        m2 m2Var = this.f375786d;
        Button buttonR = m2Var.R();
        if (buttonR != null) {
            buttonR.setText(str);
        }
        com.tencent.mm.sdk.platformtools.m2.j(m2Var.k(), "updateButtonText=" + str, null);
        SnsMethodCalculate.markEndTimeMs("updateButtonText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$fillLivingViewInfo$1");
    }
}

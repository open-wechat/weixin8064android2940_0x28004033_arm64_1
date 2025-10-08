package com.tencent.mm.plugin.sns.ui;

import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class qn implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ rn f160385d;

    public qn(rn rnVar) {
        this.f160385d = rnVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4$2");
        rn rnVar = this.f160385d;
        if (SnsSightPlayerUI.M6(rnVar.f160473d).getVisibility() != 0) {
            SnsSightPlayerUI.M6(rnVar.f160473d).setVisibility(0);
            SnsSightPlayerUI.M6(rnVar.f160473d).startAnimation(AnimationUtils.loadAnimation(rnVar.f160473d.getContext(), R.anim.bc));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4$2");
    }
}

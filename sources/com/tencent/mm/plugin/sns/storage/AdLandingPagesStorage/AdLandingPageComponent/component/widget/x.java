package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.r3;

/* loaded from: classes13.dex */
public class x implements l {

    /* renamed from: a */
    public final /* synthetic */ AdlandingVideoSightView f156060a;

    public x(AdlandingVideoSightView adlandingVideoSightView) {
        this.f156060a = adlandingVideoSightView;
    }

    public void a(u uVar, int i16) {
        r3 r3Var;
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingVideoSightView$1");
        AdlandingVideoSightView adlandingVideoSightView = this.f156060a;
        if (-1 == i16) {
            r3 r3Var2 = adlandingVideoSightView.L;
            if (r3Var2 != null) {
                r3Var2.onError(0, 0);
            }
        } else if (i16 == 0 && (r3Var = adlandingVideoSightView.L) != null) {
            r3Var.onCompletion();
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingVideoSightView$1");
    }
}

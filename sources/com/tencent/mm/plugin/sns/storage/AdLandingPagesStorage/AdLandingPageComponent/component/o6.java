package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o6 extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ float f155654a;

    public o6(u6 u6Var, float f16) {
        this.f155654a = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        SnsMethodCalculate.markStartTimeMs("getOutline", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$2");
        if (view != null) {
            view.getWidth();
            view.getHeight();
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f155654a);
        }
        SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$2");
    }
}

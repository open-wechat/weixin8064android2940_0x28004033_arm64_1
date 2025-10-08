package aw3;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ FlyingFlipAnimView f10170a;

    public e(FlyingFlipAnimView flyingFlipAnimView) {
        this.f10170a = flyingFlipAnimView;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        SnsMethodCalculate.markStartTimeMs("getOutline", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$mCardOutlineProvider$1");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        int i16 = FlyingFlipAnimView.F;
        SnsMethodCalculate.markStartTimeMs("access$getMCardW$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        FlyingFlipAnimView flyingFlipAnimView = this.f10170a;
        int i17 = flyingFlipAnimView.f154094d;
        SnsMethodCalculate.markEndTimeMs("access$getMCardW$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        SnsMethodCalculate.markStartTimeMs("access$getMCardH$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        int i18 = flyingFlipAnimView.f154095e;
        SnsMethodCalculate.markEndTimeMs("access$getMCardH$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        SnsMethodCalculate.markStartTimeMs("access$getMCardRadius$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        float f16 = flyingFlipAnimView.f154096f;
        SnsMethodCalculate.markEndTimeMs("access$getMCardRadius$p", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        outline.setRoundRect(0, 0, i17, i18, f16);
        SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView$mCardOutlineProvider$1");
    }
}

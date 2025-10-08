package wu3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f417382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(k0 k0Var) {
        super(0);
        this.f417382d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$onSplashCardAnimEnd$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$onSplashCardAnimEnd$1");
        StringBuilder sb6 = new StringBuilder("onSplashCardAnimEnd, isPaused=");
        k0 k0Var = this.f417382d;
        sb6.append(k0.b(k0Var));
        m2.j("AdLookbookLogic", sb6.toString(), null);
        if (!k0.b(k0Var)) {
            SnsMethodCalculate.markStartTimeMs("access$triggerVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            k0Var.p();
            SnsMethodCalculate.markEndTimeMs("access$triggerVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            SnsMethodCalculate.markStartTimeMs("access$triggerPlayThemePag", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            SnsMethodCalculate.markStartTimeMs("triggerPlayThemePag", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            k0Var.f417430j.postDelayed(new i0(k0Var), 150L);
            SnsMethodCalculate.markEndTimeMs("triggerPlayThemePag", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            SnsMethodCalculate.markEndTimeMs("access$triggerPlayThemePag", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        }
        SnsMethodCalculate.markStartTimeMs("access$isShowCharmImage", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        boolean zE = k0Var.e();
        SnsMethodCalculate.markEndTimeMs("access$isShowCharmImage", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        if (zE) {
            SnsMethodCalculate.markStartTimeMs("access$getMLookbookContext$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            t tVar = k0Var.f417438r;
            SnsMethodCalculate.markEndTimeMs("access$getMLookbookContext$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            ImageView imageViewA = tVar != null ? tVar.a() : null;
            if (imageViewA != null) {
                imageViewA.setVisibility(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$onSplashCardAnimEnd$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$onSplashCardAnimEnd$1");
        return f0Var;
    }
}

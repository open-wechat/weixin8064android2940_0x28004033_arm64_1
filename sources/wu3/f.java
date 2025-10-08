package wu3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f417364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f417364d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$mTipLayoutExtraRightPadding$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$mTipLayoutExtraRightPadding$2");
        l0 l0Var = s0.f417476v;
        SnsMethodCalculate.markStartTimeMs("access$getMContext$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        g gVar = this.f417364d;
        Context context = gVar.f417371d;
        SnsMethodCalculate.markEndTimeMs("access$getMContext$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        SnsMethodCalculate.markStartTimeMs("access$getMLookbookCardInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        SnsMethodCalculate.markEndTimeMs("access$getMLookbookCardInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        uq3.r rVarE = gVar.f417374g.e();
        SnsMethodCalculate.markStartTimeMs("access$getMItemSize$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        SnsMethodCalculate.markEndTimeMs("access$getMItemSize$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        gVar.f417373f.getClass();
        SnsMethodCalculate.markStartTimeMs("getItemCardHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        SnsMethodCalculate.markEndTimeMs("getItemCardHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        Integer numValueOf = Integer.valueOf((int) (l0Var.a(context, rVarE, r4.f417475d).x * 0.8f));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$mTipLayoutExtraRightPadding$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$mTipLayoutExtraRightPadding$2");
        return numValueOf;
    }
}

package wu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h1 f417357d;

    public c1(h1 h1Var) {
        this.f417357d = h1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$1$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/SplashCardLogic$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("SplashCardLogic", "onClick", null);
        SnsMethodCalculate.markStartTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        h1 h1Var = this.f417357d;
        v0 v0Var = h1Var.f417389c;
        SnsMethodCalculate.markEndTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        v0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onSplashCardClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        u0 u0Var = v0Var.f417524h;
        if (u0Var != null) {
            int iA = u0Var.a() + 1;
            SnsMethodCalculate.markStartTimeMs("setClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            u0Var.f417515h = iA;
            SnsMethodCalculate.markEndTimeMs("setClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            m2.j("AdLookbookStatistic.splashCard", "onSplashCardClick, clickCount=" + u0Var.a(), null);
        } else {
            m2.e("AdLookbookStatistic.splashCard", "onSplashCardClick, data==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onSplashCardClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        SnsMethodCalculate.markStartTimeMs("access$getMOnCardClickAction$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        di5.l lVar = h1Var.f417395i;
        SnsMethodCalculate.markEndTimeMs("access$getMOnCardClickAction$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        if (lVar != null) {
            kotlin.jvm.internal.o.d(view);
            lVar.invoke(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/SplashCardLogic$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$1$1");
    }
}

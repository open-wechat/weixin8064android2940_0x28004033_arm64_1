package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f417469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f417470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f417471f;

    public r0(s0 s0Var, kotlin.jvm.internal.g0 g0Var, MMPAGView mMPAGView) {
        this.f417469d = s0Var;
        this.f417470e = g0Var;
        this.f417471f = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$startPlayThemePag$2$1");
        SnsMethodCalculate.markStartTimeMs("access$setMIsThemePagNeedReplay$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        s0 s0Var = this.f417469d;
        s0Var.f417488l = false;
        SnsMethodCalculate.markEndTimeMs("access$setMIsThemePagNeedReplay$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        SnsMethodCalculate.markStartTimeMs("access$showThemePagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        s0Var.g(false);
        SnsMethodCalculate.markEndTimeMs("access$showThemePagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        StringBuilder sb6 = new StringBuilder("doPlay themePag, needReplay=true, progress=");
        SnsMethodCalculate.markStartTimeMs("access$getMThemePagPlayProgress$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        double d16 = s0Var.f417487k;
        SnsMethodCalculate.markEndTimeMs("access$getMThemePagPlayProgress$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        sb6.append(d16);
        sb6.append(", delay=");
        sb6.append(this.f417470e.f292780d);
        m2.j("AdLookbookPagAnimLogic", sb6.toString(), null);
        try {
            this.f417471f.g();
        } catch (Throwable th6) {
            pw3.p.c("AdLookbookPagAnimLogic", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$startPlayThemePag$2$1");
    }
}

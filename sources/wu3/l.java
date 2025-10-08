package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public q84 f417447a;

    /* renamed from: b, reason: collision with root package name */
    public long f417448b = 4000;

    /* renamed from: c, reason: collision with root package name */
    public long f417449c = 1000;

    public final q84 a() {
        SnsMethodCalculate.markStartTimeMs("getCardMedia", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
        q84 q84Var = this.f417447a;
        SnsMethodCalculate.markEndTimeMs("getCardMedia", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
        return q84Var;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
        StringBuilder sb6 = new StringBuilder("[delay=");
        sb6.append(this.f417448b);
        sb6.append(", duration=");
        sb6.append(this.f417449c);
        sb6.append(", mediaId=");
        q84 q84Var = this.f417447a;
        sb6.append(q84Var != null ? q84Var.f408099d : null);
        sb6.append(']');
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
        return string;
    }
}

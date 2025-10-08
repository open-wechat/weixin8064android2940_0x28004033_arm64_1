package wu3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import mx3.k1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final p f417464d = new p(null);

    /* renamed from: a, reason: collision with root package name */
    public String f417465a;

    /* renamed from: b, reason: collision with root package name */
    public int f417466b;

    /* renamed from: c, reason: collision with root package name */
    public q84 f417467c;

    @k1(resType = 5)
    private AdClickActionInfo clickActionInfo;

    public final AdClickActionInfo a() {
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        AdClickActionInfo adClickActionInfo = this.clickActionInfo;
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        return adClickActionInfo;
    }

    public final q84 b() {
        SnsMethodCalculate.markStartTimeMs("getMedia", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        q84 q84Var = this.f417467c;
        SnsMethodCalculate.markEndTimeMs("getMedia", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        return q84Var;
    }

    public final boolean c() {
        SnsMethodCalculate.markStartTimeMs("isSight", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        boolean z16 = this.f417466b == 2;
        SnsMethodCalculate.markEndTimeMs("isSight", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        return z16;
    }

    public final void d(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("setClickActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        this.clickActionInfo = adClickActionInfo;
        SnsMethodCalculate.markEndTimeMs("setClickActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
    }
}

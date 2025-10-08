package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import s65.u1;

/* loaded from: classes4.dex */
public final class o0 implements u1 {

    /* renamed from: a */
    public final /* synthetic */ s0 f417460a;

    public o0(s0 s0Var) {
        this.f417460a = s0Var;
    }

    @Override // s65.u1
    public void onFlush() {
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$mPagUpdateListener$1");
        s0 s0Var = this.f417460a;
        s0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        long j16 = s0Var.f417491o;
        SnsMethodCalculate.markEndTimeMs("getMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        if (j16 == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            s0Var.f417491o = jCurrentTimeMillis;
            SnsMethodCalculate.markEndTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            s0Var.f(0);
        }
        SnsMethodCalculate.markStartTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        int i16 = s0Var.f417490n;
        SnsMethodCalculate.markEndTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        s0Var.f(i16 + 1);
        SnsMethodCalculate.markStartTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        int i17 = s0Var.f417490n;
        SnsMethodCalculate.markEndTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        if (i17 >= 60) {
            if (s0Var.c() == Integer.MAX_VALUE) {
                int iC = s0Var.c() - 1;
                SnsMethodCalculate.markStartTimeMs("setMFrameRate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                s0Var.f417492p = iC;
                SnsMethodCalculate.markEndTimeMs("setMFrameRate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                s0Var.f(0);
                SnsMethodCalculate.markStartTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                s0Var.f417491o = 0L;
                SnsMethodCalculate.markEndTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$mPagUpdateListener$1");
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("getMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            long j17 = s0Var.f417491o;
            SnsMethodCalculate.markEndTimeMs("getMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            long j18 = jCurrentTimeMillis2 - j17;
            if (j18 != 0) {
                SnsMethodCalculate.markStartTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                int i18 = s0Var.f417490n;
                SnsMethodCalculate.markEndTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                float f16 = (i18 * 1000.0f) / j18;
                s0Var.c();
                if (f16 < s0Var.c()) {
                    SnsMethodCalculate.markStartTimeMs("setMFrameRate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                    s0Var.f417492p = (int) f16;
                    SnsMethodCalculate.markEndTimeMs("setMFrameRate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                }
            }
            s0Var.f(0);
            SnsMethodCalculate.markStartTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            s0Var.f417491o = 0L;
            SnsMethodCalculate.markEndTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$mPagUpdateListener$1");
    }
}

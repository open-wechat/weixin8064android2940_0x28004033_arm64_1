package wu3;

import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ h1 f417360d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(h1 h1Var) {
        super(2);
        this.f417360d = h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int i16;
        String str = "invoke";
        String str2 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$mVideoPlayUpdateCallback$1";
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$mVideoPlayUpdateCallback$1");
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$mVideoPlayUpdateCallback$1");
        SnsMethodCalculate.markStartTimeMs("access$getMSplashCardInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        h1 h1Var = this.f417360d;
        l lVar = h1Var.f417401o;
        SnsMethodCalculate.markEndTimeMs("access$getMSplashCardInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        if (lVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            SnsMethodCalculate.markEndTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            v0 v0Var = h1Var.f417389c;
            v0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onSplashCardVideoPlaying", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            u0 u0Var = v0Var.f417524h;
            if (u0Var != null) {
                if (iIntValue > 0) {
                    u0Var.i(1);
                }
                if (iIntValue2 > 0) {
                    int i17 = iIntValue > iIntValue2 ? iIntValue2 : iIntValue;
                    SnsMethodCalculate.markStartTimeMs("setDurationMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                    u0Var.f417508a = iIntValue2;
                    SnsMethodCalculate.markEndTimeMs("setDurationMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                    i16 = i17;
                } else {
                    i16 = iIntValue;
                }
                SnsMethodCalculate.markStartTimeMs("setPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                u0Var.f417510c = i16;
                SnsMethodCalculate.markEndTimeMs("setPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                SnsMethodCalculate.markStartTimeMs("setMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                u0Var.f417511d = i16;
                SnsMethodCalculate.markEndTimeMs("setMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                u0Var.h(i16);
            } else {
                m2.e("AdLookbookStatistic.splashCard", "onSplashCardVideoPlaying, data==null", null);
            }
            SnsMethodCalculate.markEndTimeMs("onSplashCardVideoPlaying", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            SnsMethodCalculate.markStartTimeMs("getAnimDelay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
            SnsMethodCalculate.markEndTimeMs("getAnimDelay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
            SnsMethodCalculate.markStartTimeMs("access$getMIsPlayedAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            SnsMethodCalculate.markEndTimeMs("access$getMIsPlayedAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            SnsMethodCalculate.markStartTimeMs("access$getMIsPlayingAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            SnsMethodCalculate.markEndTimeMs("access$getMIsPlayingAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            long j16 = iIntValue;
            SnsMethodCalculate.markStartTimeMs("getAnimDelay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
            long j17 = lVar.f417448b;
            SnsMethodCalculate.markEndTimeMs("getAnimDelay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
            if (j16 >= j17) {
                SnsMethodCalculate.markStartTimeMs("access$getMIsPlayedAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                boolean z16 = h1Var.f417399m;
                SnsMethodCalculate.markEndTimeMs("access$getMIsPlayedAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                if (!z16) {
                    SnsMethodCalculate.markStartTimeMs("access$getMIsPlayingAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                    boolean z17 = h1Var.f417398l;
                    SnsMethodCalculate.markEndTimeMs("access$getMIsPlayingAnim$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                    if (!z17) {
                        SnsMethodCalculate.markStartTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                        SnsMethodCalculate.markEndTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                        v0Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("onSplashCardVideoPlayEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
                        u0 u0Var2 = v0Var.f417524h;
                        if (u0Var2 != null) {
                            u0Var2.i(1);
                            SnsMethodCalculate.markStartTimeMs("setFinishPlayCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                            u0Var2.f417509b = 1;
                            SnsMethodCalculate.markEndTimeMs("setFinishPlayCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                            int iAbs = Math.abs(u0Var2.g() - u0Var2.b());
                            m2.j("AdLookbookStatistic.splashCard", "onSplashCardVideoPlayEnd, durationMs=" + u0Var2.b() + ", playTime=" + u0Var2.g() + ", delta=" + iAbs, null);
                            if (u0Var2.b() > 0 && iAbs < 1000) {
                                int iB = u0Var2.b();
                                SnsMethodCalculate.markStartTimeMs("setPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                                u0Var2.f417510c = iB;
                                SnsMethodCalculate.markEndTimeMs("setPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                                int iB2 = u0Var2.b();
                                SnsMethodCalculate.markStartTimeMs("setMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                                u0Var2.f417511d = iB2;
                                SnsMethodCalculate.markEndTimeMs("setMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                                u0Var2.h(u0Var2.b());
                            }
                        } else {
                            m2.e("AdLookbookStatistic.splashCard", "onSplashCardVideoPlayEnd, data==null", null);
                        }
                        SnsMethodCalculate.markEndTimeMs("onSplashCardVideoPlayEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
                        SnsMethodCalculate.markStartTimeMs("access$stopVideoUpdateTimer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                        h1Var.g();
                        SnsMethodCalculate.markEndTimeMs("access$stopVideoUpdateTimer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                        SnsMethodCalculate.markStartTimeMs("access$startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                        SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                        m2.j("SplashCardLogic", "startAnim", null);
                        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                        RoundedCornerFrameLayout roundedCornerFrameLayout = h1Var.f417390d;
                        if (roundedCornerFrameLayout == null) {
                            SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                        } else {
                            h0Var.f292782d = roundedCornerFrameLayout;
                            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
                            OverScrollRecyclerView overScrollRecyclerViewB = h1Var.f417387a.b();
                            if (overScrollRecyclerViewB == null) {
                                SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                            } else {
                                h0Var2.f292782d = overScrollRecyclerViewB;
                                l lVar2 = h1Var.f417401o;
                                if (lVar2 == null) {
                                    SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                                } else {
                                    kotlin.jvm.internal.h0 h0Var3 = new kotlin.jvm.internal.h0();
                                    s sVar = h1Var.f417402p;
                                    if (sVar == null) {
                                        SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                                    } else {
                                        h0Var3.f292782d = sVar;
                                        if (h1Var.f417399m || h1Var.f417398l) {
                                            m2.j("SplashCardLogic", "startAnim, isPlayed=" + h1Var.f417399m + ", isPlaying=" + h1Var.f417398l, null);
                                            SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                                        } else {
                                            h1Var.f417398l = true;
                                            h1Var.f417399m = true;
                                            m2.j("SplashCardLogic", "doAnim", null);
                                            h1Var.e(true);
                                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                            valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
                                            SnsMethodCalculate.markStartTimeMs("getAnimDuration", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
                                            long j18 = lVar2.f417449c;
                                            SnsMethodCalculate.markEndTimeMs("getAnimDuration", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$SplashCardInfo");
                                            valueAnimatorOfFloat.setDuration(j18);
                                            valueAnimatorOfFloat.addUpdateListener(new f1(h0Var3, h0Var, h0Var2, h1Var));
                                            valueAnimatorOfFloat.addListener(new g1(h1Var, h0Var2, h0Var));
                                            h1Var.f417406t = valueAnimatorOfFloat;
                                            valueAnimatorOfFloat.start();
                                            SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                                        }
                                    }
                                }
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("access$startAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                    }
                }
            }
            str = "invoke";
            str2 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$mVideoPlayUpdateCallback$1";
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs(str, str2);
        return f0Var;
    }
}

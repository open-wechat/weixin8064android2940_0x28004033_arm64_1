package su3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f359198d;

    public x(z zVar) {
        this.f359198d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic$mTouchActionListener$1$onActionUp$1");
        z zVar = this.f359198d;
        m2.j(z.a(zVar), "onActionUp, doSlideJump", null);
        b0 b0Var = zVar.c().f359078g;
        if (b0Var != null) {
            SnsMethodCalculate.markStartTimeMs("onSlideJumpSuccess", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            b0Var.f359057h++;
            m2.j("SlideFullCardAdChannelData", "onSlideJumpSuccess, total=" + b0Var.f359057h, null);
            SnsMethodCalculate.markEndTimeMs("onSlideJumpSuccess", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        }
        zVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doSlideJump", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        c0 c0Var = zVar.f359226b;
        au3.n nVar = c0Var.f359077f;
        if (nVar != null) {
            int i16 = pw3.l0.R(zVar.f359228d) ? 1 : 2;
            m2.j(zVar.f359227c, "doSlideJump, nativeSightType=" + i16, null);
            uq3.x0 x0Var = zVar.f359229e;
            nVar.n(new au3.c(x0Var != null ? x0Var.overSlideJumpInfo : null, zVar.f359228d, 0, null, false, i16, false, null, 220, null));
            nVar.k(c0Var.f359072a);
        }
        SnsMethodCalculate.markEndTimeMs("doSlideJump", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic$mTouchActionListener$1$onActionUp$1");
    }
}

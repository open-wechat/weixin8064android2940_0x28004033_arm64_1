package nr3;

import android.animation.AnimatorSet;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView;

/* loaded from: classes4.dex */
public final class g4 implements au3.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vu3.d f313651a;

    public g4(vu3.d dVar) {
        this.f313651a = dVar;
    }

    @Override // au3.w
    public void a(int i16) {
        SnsAdTimelineVideoView snsAdTimelineVideoView;
        SnsMethodCalculate.markStartTimeMs("seek", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createFullCardAdLandingPageJumpAnimInfo$1$seekable$1");
        vu3.d dVar = this.f313651a;
        vu3.c cVar = dVar.T;
        if (cVar == null || !cVar.f386203c) {
            f9 f9Var = dVar.f386224o;
            if (f9Var != null && (snsAdTimelineVideoView = f9Var.f158536g) != null && snsAdTimelineVideoView.getVisibility() == 0) {
                SnsAdTimelineVideoView snsAdTimelineVideoView2 = dVar.f386224o.f158536g;
                snsAdTimelineVideoView2.getClass();
                SnsMethodCalculate.markStartTimeMs("replayVideos", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
                f4.a aVar = snsAdTimelineVideoView2.A;
                if (aVar != null) {
                    aVar.accept(Boolean.TRUE);
                }
                snsAdTimelineVideoView2.k(0, false);
                SnsMethodCalculate.markEndTimeMs("replayVideos", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
                com.tencent.mm.sdk.platformtools.m2.j("ClickActionHelper", "seek newVideoView to 0", null);
            }
        } else {
            SnsTimelineVideoView snsTimelineVideoView = dVar.f386232w;
            if (snsTimelineVideoView != null) {
                snsTimelineVideoView.J(0, false);
                com.tencent.mm.sdk.platformtools.m2.j("ClickActionHelper", "seek onlineVideoView to 0", null);
            }
        }
        vu3.c cVar2 = dVar.T;
        if (cVar2 != null) {
            vz3.l lVar = cVar2.f386205e;
            if (lVar != null) {
                lVar.e();
                com.tencent.mm.sdk.platformtools.m2.j("ClickActionHelper", "onCardClickAnimEnd", null);
            }
            if (cVar2.f386206f != null) {
                cVar2.f386206f.onAnimationEnd(new AnimatorSet());
                com.tencent.mm.sdk.platformtools.m2.j("ClickActionHelper", "mClickToLandingPageAnimListener onCardClickAnimEnd", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("seek", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createFullCardAdLandingPageJumpAnimInfo$1$seekable$1");
    }
}

package jz3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.api.ITPPlayer;
import nt0.kc;
import pp2.ma;

/* loaded from: classes4.dex */
public final class h0 implements ma {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f284987d;

    public h0(n0 n0Var) {
        this.f284987d = n0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        SnsMethodCalculate.markEndTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        n0.a0(this.f284987d);
        SnsMethodCalculate.markEndTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        int i18 = n0.F1;
        SnsMethodCalculate.markStartTimeMs("access$getPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        n0 n0Var = this.f284987d;
        long j16 = n0Var.B1;
        SnsMethodCalculate.markEndTimeMs("access$getPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        long jC = kc.c();
        SnsMethodCalculate.markStartTimeMs("access$getStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        long j17 = n0Var.C1;
        SnsMethodCalculate.markEndTimeMs("access$getStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        n0.Z(n0Var, j16 + (jC - j17));
        n0.a0(n0Var);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        int i16 = n0.F1;
        SnsMethodCalculate.markStartTimeMs("access$dismissLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        this.f284987d.c0();
        SnsMethodCalculate.markEndTimeMs("access$dismissLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        FrameLayout frameLayoutY = n0.Y(this.f284987d);
        if (frameLayoutY != null) {
            frameLayoutY.setAlpha(1.0f);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        int i16 = n0.F1;
        SnsMethodCalculate.markStartTimeMs("access$setVideoPlayStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        n0 n0Var = this.f284987d;
        n0Var.f285063y1 = true;
        SnsMethodCalculate.markEndTimeMs("access$setVideoPlayStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        SnsMethodCalculate.markStartTimeMs("access$isExposeStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        boolean z16 = n0Var.f285062x1;
        SnsMethodCalculate.markEndTimeMs("access$isExposeStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        if (!z16) {
            SnsMethodCalculate.markStartTimeMs("access$setStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0Var.C1 = 0L;
            SnsMethodCalculate.markEndTimeMs("access$setStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0.Z(n0Var, 0L);
            SnsMethodCalculate.markStartTimeMs("access$setClickTimeStampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0Var.A1 = 0L;
            SnsMethodCalculate.markEndTimeMs("access$setClickTimeStampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            long jC = kc.c();
            SnsMethodCalculate.markStartTimeMs("access$setBeginTimestampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0Var.f285064z1 = jC;
            SnsMethodCalculate.markEndTimeMs("access$setBeginTimestampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        }
        long jC2 = kc.c();
        SnsMethodCalculate.markStartTimeMs("access$setStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        n0Var.C1 = jC2;
        SnsMethodCalculate.markEndTimeMs("access$setStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
        SnsMethodCalculate.markEndTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1$1");
    }
}

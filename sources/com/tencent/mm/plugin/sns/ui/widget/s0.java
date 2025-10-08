package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes4.dex */
public class s0 implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdStreamVideoView f161394d;

    public s0(SnsAdStreamVideoView snsAdStreamVideoView) {
        this.f161394d = snsAdStreamVideoView;
    }

    @Override // oq3.e
    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView$1");
        int i17 = SnsAdStreamVideoView.I1;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        SnsAdStreamVideoView snsAdStreamVideoView = this.f161394d;
        boolean zJ0 = snsAdStreamVideoView.j0(i16, true);
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        if (zJ0) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
            snsAdStreamVideoView.U(false);
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        }
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        VideoPlayerSeekBar videoPlayerSeekBar = snsAdStreamVideoView.f179447o;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        videoPlayerSeekBar.setIsPlay(true);
        SnsMethodCalculate.markEndTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView$1");
    }

    @Override // oq3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView$1");
        int i16 = SnsAdStreamVideoView.I1;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        e4 e4Var = this.f161394d.H1;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        e4Var.d();
        SnsMethodCalculate.markEndTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView$1");
    }

    @Override // oq3.e
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView$1");
        SnsMethodCalculate.markEndTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView$1");
    }
}

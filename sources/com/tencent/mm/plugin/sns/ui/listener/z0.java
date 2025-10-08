package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f159861d;

    /* renamed from: e */
    public final /* synthetic */ TimelineClickListener$5 f159862e;

    public z0(TimelineClickListener$5 timelineClickListener$5, long j16) {
        this.f159862e = timelineClickListener$5;
        this.f159861d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$1");
        TimelineClickListener$5 timelineClickListener$5 = this.f159862e;
        if (i.r(timelineClickListener$5.f159740d) == null) {
            m2.s("MicroMsg.TimelineClickListener", "timelineBackAnimation==null", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$1");
            return;
        }
        if (i.s(timelineClickListener$5.f159740d) instanceof SnsTimeLineUI) {
            ((SnsTimeLineUI) i.s(timelineClickListener$5.f159740d)).E7(true);
        }
        i.r(timelineClickListener$5.f159740d).a(this.f159861d);
        ly3.w wVarR = i.r(timelineClickListener$5.f159740d);
        y0 y0Var = new y0(this);
        wVarR.getClass();
        SnsMethodCalculate.markStartTimeMs("setAnimationListener", "com.tencent.mm.plugin.sns.ui.animation.timeline.BaseTimelineBackAnimation");
        wVarR.f301406b = y0Var;
        SnsMethodCalculate.markEndTimeMs("setAnimationListener", "com.tencent.mm.plugin.sns.ui.animation.timeline.BaseTimelineBackAnimation");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$1");
    }
}

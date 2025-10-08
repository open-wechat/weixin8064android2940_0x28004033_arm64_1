package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f159847d;

    /* renamed from: e */
    public final /* synthetic */ TimelineClickListener$4 f159848e;

    public t0(TimelineClickListener$4 timelineClickListener$4, long j16) {
        this.f159848e = timelineClickListener$4;
        this.f159847d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$1");
        TimelineClickListener$4 timelineClickListener$4 = this.f159848e;
        if (i.p(timelineClickListener$4.f159739d) == null) {
            m2.s("MicroMsg.TimelineClickListener", "timelineClickAnimation==null", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$1");
            return;
        }
        i.p(timelineClickListener$4.f159739d).a(this.f159847d);
        ly3.y yVarP = i.p(timelineClickListener$4.f159739d);
        s0 s0Var = new s0(this);
        yVarP.getClass();
        SnsMethodCalculate.markStartTimeMs("setAnimationListener", "com.tencent.mm.plugin.sns.ui.animation.timeline.BaseTimelineClickAnimation");
        yVarP.f301410b = s0Var;
        SnsMethodCalculate.markEndTimeMs("setAnimationListener", "com.tencent.mm.plugin.sns.ui.animation.timeline.BaseTimelineClickAnimation");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$1");
    }
}

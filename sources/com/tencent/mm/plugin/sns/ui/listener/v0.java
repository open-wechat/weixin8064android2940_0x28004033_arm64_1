package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f159851d;

    /* renamed from: e */
    public final /* synthetic */ TimelineClickListener$4 f159852e;

    public v0(TimelineClickListener$4 timelineClickListener$4, long j16) {
        this.f159852e = timelineClickListener$4;
        this.f159851d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$2");
        TimelineClickListener$4 timelineClickListener$4 = this.f159852e;
        if (i.q(timelineClickListener$4.f159739d) == null) {
            m2.s("MicroMsg.TimelineClickListener", "detailItemClickAnimation==null", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$2");
            return;
        }
        i.q(timelineClickListener$4.f159739d).a(this.f159851d);
        ky3.j jVarQ = i.q(timelineClickListener$4.f159739d);
        u0 u0Var = new u0(this);
        jVarQ.getClass();
        SnsMethodCalculate.markStartTimeMs("setAnimationListener", "com.tencent.mm.plugin.sns.ui.animation.detail.BaseDetailItemClickAnimation");
        jVarQ.f294612b = u0Var;
        SnsMethodCalculate.markEndTimeMs("setAnimationListener", "com.tencent.mm.plugin.sns.ui.animation.detail.BaseDetailItemClickAnimation");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$2");
    }
}

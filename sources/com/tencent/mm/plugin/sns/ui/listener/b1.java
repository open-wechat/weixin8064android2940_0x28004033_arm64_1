package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f159746d;

    /* renamed from: e */
    public final /* synthetic */ TimelineClickListener$5 f159747e;

    public b1(TimelineClickListener$5 timelineClickListener$5, long j16) {
        this.f159747e = timelineClickListener$5;
        this.f159746d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$2");
        TimelineClickListener$5 timelineClickListener$5 = this.f159747e;
        if (i.t(timelineClickListener$5.f159740d) == null) {
            m2.s("MicroMsg.TimelineClickListener", "detailItemBackAnimation==null", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$2");
            return;
        }
        i.t(timelineClickListener$5.f159740d).a(this.f159746d);
        ky3.i iVarT = i.t(timelineClickListener$5.f159740d);
        a1 a1Var = new a1(this);
        iVarT.getClass();
        SnsMethodCalculate.markStartTimeMs("setAnimationListener", "com.tencent.mm.plugin.sns.ui.animation.detail.BaseDetailItemBackAnimation");
        iVarT.f294610b = a1Var;
        SnsMethodCalculate.markEndTimeMs("setAnimationListener", "com.tencent.mm.plugin.sns.ui.animation.detail.BaseDetailItemBackAnimation");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$2");
    }
}

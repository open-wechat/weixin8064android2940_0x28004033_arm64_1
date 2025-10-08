package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class y0 implements ly3.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f159859a;

    public y0(z0 z0Var) {
        this.f159859a = z0Var;
    }

    @Override // ly3.x
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$1$1");
        m2.j("MicroMsg.TimelineClickListener", "timeline back animation end", null);
        boolean z16 = i.r(this.f159859a.f159862e.f159740d) instanceof ly3.z0;
        i iVar = this.f159859a.f159862e.f159740d;
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.f159797e = null;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (i.s(this.f159859a.f159862e.f159740d) instanceof SnsTimeLineUI) {
            if (z16) {
                SnsTimeLineUI snsTimeLineUI = (SnsTimeLineUI) i.s(this.f159859a.f159862e.f159740d);
                snsTimeLineUI.getClass();
                SnsMethodCalculate.markStartTimeMs("setPlayAnimationWithoutNotify", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                if (snsTimeLineUI.f157718z != null) {
                    m2.j("MicroMsg.SnsTimeLineUI", "set play animation %s without notify", Boolean.FALSE);
                    fy3.z zVar = snsTimeLineUI.f157718z;
                    zVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("setPlayAnimationWithoutNotify", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
                    zVar.f234244g = false;
                    SnsMethodCalculate.markEndTimeMs("setPlayAnimationWithoutNotify", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
                }
                SnsMethodCalculate.markEndTimeMs("setPlayAnimationWithoutNotify", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            } else {
                ((SnsTimeLineUI) i.s(this.f159859a.f159862e.f159740d)).E7(false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$1$1");
    }

    @Override // ly3.x
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$1$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$1$1");
    }
}

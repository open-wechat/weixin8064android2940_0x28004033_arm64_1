package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class u0 implements ly3.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f159850a;

    public u0(v0 v0Var) {
        this.f159850a = v0Var;
    }

    @Override // ly3.x
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$2$1");
        m2.j("MicroMsg.TimelineClickListener", "detail click animation end", null);
        i iVar = this.f159850a.f159852e.f159739d;
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.f159798f = null;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$2$1");
    }

    @Override // ly3.x
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$2$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4$2$1");
    }
}

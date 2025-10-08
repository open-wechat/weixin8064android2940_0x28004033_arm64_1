package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class a1 implements ly3.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f159742a;

    public a1(b1 b1Var) {
        this.f159742a = b1Var;
    }

    @Override // ly3.x
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$2$1");
        m2.j("MicroMsg.TimelineClickListener", "detail back animation end", null);
        i iVar = this.f159742a.f159747e.f159740d;
        SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.f159799g = null;
        SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$2$1");
    }

    @Override // ly3.x
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$2$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5$2$1");
    }
}

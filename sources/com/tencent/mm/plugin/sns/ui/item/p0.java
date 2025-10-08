package com.tencent.mm.plugin.sns.ui.item;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f159488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f159489e;

    public p0(s0 s0Var, int i16, r0 r0Var) {
        this.f159488d = i16;
        this.f159489e = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$1");
        m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "enable touch, delay=" + this.f159488d, null);
        this.f159489e.K0.setTouchEnabled(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$1");
    }
}

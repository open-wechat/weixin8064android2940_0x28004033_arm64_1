package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p6 {

    /* renamed from: a, reason: collision with root package name */
    public static final p6 f154818a = new p6();

    public final void a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("dealTimeLineFeedDelete", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", "dealTimeLineDelete >> snsLocalIdd: " + i16 + ", createTime: " + i17, null);
        oc4.x xVar = (oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class));
        xVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(xVar.f317919d, "deleteTimeLineFeedFakeVideo >> snsLocalId: " + i16 + ", createTime: " + i17, null);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new oc4.j(i16, i17, xVar, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("dealTimeLineFeedDelete", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
    }
}

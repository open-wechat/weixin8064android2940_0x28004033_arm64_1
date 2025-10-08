package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class r2 implements p2 {

    /* renamed from: a */
    public long f83303a;

    /* renamed from: b */
    public final /* synthetic */ t2 f83304b;

    public r2(t2 t2Var, o2 o2Var) {
        this.f83304b = t2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.p2
    public void b() {
        boolean z16 = x8.f182599a;
        this.f83304b.f83316e = System.currentTimeMillis() - this.f83303a;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.p2
    public long getStartTime() {
        return this.f83303a;
    }
}

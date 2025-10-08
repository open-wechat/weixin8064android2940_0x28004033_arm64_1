package com.tencent.mm.app;

import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;

/* loaded from: classes8.dex */
public class f implements z3 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandProfile f50734d;

    public f(AppBrandProfile appBrandProfile) {
        this.f50734d = appBrandProfile;
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        this.f50734d.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(365L, 3L, 1L, false);
        KVCommCrossProcessReceiver.d();
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
    }
}

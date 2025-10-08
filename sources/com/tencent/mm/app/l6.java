package com.tencent.mm.app;

import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;

/* loaded from: classes8.dex */
public class l6 implements z3 {

    /* renamed from: d */
    public final /* synthetic */ SupportProfile f50919d;

    public l6(SupportProfile supportProfile) {
        this.f50919d = supportProfile;
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        this.f50919d.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(637L, 0L, 1L, false);
        KVCommCrossProcessReceiver.d();
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
    }
}

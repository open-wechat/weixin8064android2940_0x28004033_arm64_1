package com.tencent.mm.app;

import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;

/* loaded from: classes11.dex */
public class s6 implements z3 {

    /* renamed from: d */
    public final /* synthetic */ ToolsProfile f51172d;

    public s6(ToolsProfile toolsProfile) {
        this.f51172d = toolsProfile;
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        String str2 = ToolsProfile.f50637c;
        this.f51172d.getClass();
        KVCommCrossProcessReceiver.d();
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
    }
}

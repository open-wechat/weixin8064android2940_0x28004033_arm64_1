package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appcache.d7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class q1 implements d7 {
    @Override // com.tencent.mm.plugin.appbrand.appcache.d7
    public void z1(ICommLibReader reader) {
        kotlin.jvm.internal.o.g(reader, "reader");
        f3 f3Var = f3.f85458d;
        k2.f85501a.getClass();
        if (k2.f85512l) {
            if (q2.f85560a.a()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "onUpdateUsingVersion, block", null);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).q(new e3(reader), "MicroMsg.WxaCommLibV8SnapshotServiceImpl");
        }
    }
}

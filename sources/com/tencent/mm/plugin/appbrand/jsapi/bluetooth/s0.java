package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.backgroundrunning.MMBackgroundRunningOperationParcel;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class s0 implements com.tencent.mm.plugin.appbrand.backgroundrunning.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f75591a;

    public s0(w0 w0Var) {
        this.f75591a = w0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.t0
    public final void a(MMBackgroundRunningOperationParcel opParcel) {
        kotlin.jvm.internal.o.g(opParcel, "opParcel");
        m2.j(this.f75591a.f75620e, "onBackgroundRunningOperationReceived, opParcel: " + opParcel, null);
        if (kotlin.jvm.internal.o.b(opParcel.f72528d, this.f75591a.f75619d.f70470m) && com.tencent.mm.plugin.appbrand.backgroundrunning.w.b(opParcel.f72529e, 32) && opParcel.f72530f == 2) {
            s.s4(this.f75591a, false, 1, null);
        }
    }
}

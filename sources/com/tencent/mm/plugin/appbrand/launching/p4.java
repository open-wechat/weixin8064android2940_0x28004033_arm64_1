package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class p4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f80005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q4 f80006e;

    public p4(AtomicBoolean atomicBoolean, q4 q4Var) {
        this.f80005d = atomicBoolean;
        this.f80006e = q4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        this.f80005d.set(true);
        ((j4) this.f80006e.f80194h).invoke(y5.f80534o, null);
        return true;
    }
}

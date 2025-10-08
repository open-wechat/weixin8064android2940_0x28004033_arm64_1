package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class cd implements com.tencent.mm.ipcinvoker.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79667a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f79668b;

    public cd(String str, AtomicReference atomicReference) {
        this.f79667a = str;
        this.f79668b = atomicReference;
    }

    @Override // com.tencent.mm.ipcinvoker.s0
    public void a() {
        com.tencent.mm.ipcinvoker.d0.i(this.f79667a, this);
        AtomicReference atomicReference = this.f79668b;
        j11.z0 z0Var = (j11.z0) atomicReference.get();
        if (z0Var == null || dd.f79685a.a(z0Var)) {
            atomicReference.set(null);
        } else {
            z0Var.a();
            atomicReference.set(null);
        }
    }
}

package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class xc implements com.tencent.luggage.sdk.launching.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f80516a;

    public xc(AtomicReference atomicReference) {
        this.f80516a = atomicReference;
    }

    @Override // com.tencent.luggage.sdk.launching.i
    public void a(Parcelable parcelable) {
        AtomicReference atomicReference = this.f80516a;
        j11.z0 z0Var = (j11.z0) atomicReference.get();
        if (z0Var == null || dd.f79685a.a(z0Var)) {
            atomicReference.set(null);
        } else {
            ah0.v.V(new wc(z0Var));
        }
    }
}

package com.tencent.matrix.lifecycle.owners;

import com.tencent.matrix.lifecycle.IForegroundStatefulOwner;

/* loaded from: classes11.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f34127d = new d0();

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = f0.f34155x;
        if (f0.f34139h.isEmpty()) {
            f0.f34142k = true;
            IForegroundStatefulOwner iForegroundStatefulOwner = f0.f34145n;
            if (iForegroundStatefulOwner == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.AsyncOwner");
            }
            ((ProcessUILifecycleOwner$AsyncOwner) iForegroundStatefulOwner).turnOffAsync();
        }
        f0Var.c();
    }
}

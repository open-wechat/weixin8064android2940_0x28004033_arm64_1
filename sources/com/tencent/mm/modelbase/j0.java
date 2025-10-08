package com.tencent.mm.modelbase;

import android.os.HandlerThread;

/* loaded from: classes5.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f66564a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f66565b;

    public j0(HandlerThread thread, com.tencent.mm.sdk.platformtools.q3 handler) {
        kotlin.jvm.internal.o.g(thread, "thread");
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f66564a = thread;
        this.f66565b = handler;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.o.b(this.f66564a, j0Var.f66564a) && kotlin.jvm.internal.o.b(this.f66565b, j0Var.f66565b);
    }

    public int hashCode() {
        return (this.f66564a.hashCode() * 31) + this.f66565b.hashCode();
    }

    public String toString() {
        return "HandlerData(thread=" + this.f66564a + ", handler=" + this.f66565b + ')';
    }
}

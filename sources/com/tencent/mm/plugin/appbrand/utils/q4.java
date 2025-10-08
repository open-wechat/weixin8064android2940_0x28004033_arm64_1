package com.tencent.mm.plugin.appbrand.utils;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes8.dex */
public final class q4 {

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f85281a;

    /* renamed from: b, reason: collision with root package name */
    public final Condition f85282b;

    public q4(ReentrantLock lock, Condition condition) {
        kotlin.jvm.internal.o.g(lock, "lock");
        kotlin.jvm.internal.o.g(condition, "condition");
        this.f85281a = lock;
        this.f85282b = condition;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        return kotlin.jvm.internal.o.b(this.f85281a, q4Var.f85281a) && kotlin.jvm.internal.o.b(this.f85282b, q4Var.f85282b);
    }

    public int hashCode() {
        return (this.f85281a.hashCode() * 31) + this.f85282b.hashCode();
    }

    public String toString() {
        return "LockAndCondition(lock=" + this.f85281a + ", condition=" + this.f85282b + ')';
    }
}

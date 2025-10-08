package com.tencent.matrix.lifecycle;

/* loaded from: classes4.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f34112a;

    /* renamed from: b, reason: collision with root package name */
    public final long f34113b;

    public i0(String task, long j16) {
        kotlin.jvm.internal.o.g(task, "task");
        this.f34112a = task;
        this.f34113b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return kotlin.jvm.internal.o.b(this.f34112a, i0Var.f34112a) && this.f34113b == i0Var.f34113b;
    }

    public int hashCode() {
        String str = this.f34112a;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j16 = this.f34113b;
        return (iHashCode * 31) + ((int) (j16 ^ (j16 >>> 32)));
    }

    public String toString() {
        return "TaskInfo(task=" + this.f34112a + ", time=" + this.f34113b + ")";
    }
}

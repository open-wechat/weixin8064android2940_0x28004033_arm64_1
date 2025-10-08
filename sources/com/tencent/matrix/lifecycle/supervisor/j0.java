package com.tencent.matrix.lifecycle.supervisor;

import java.util.List;

/* loaded from: classes11.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f34257a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f34258b;

    /* renamed from: c, reason: collision with root package name */
    public final List f34259c;

    public j0(boolean z16, boolean z17, List lruKillerWhiteList) {
        kotlin.jvm.internal.o.g(lruKillerWhiteList, "lruKillerWhiteList");
        this.f34257a = z16;
        this.f34258b = z17;
        this.f34259c = lruKillerWhiteList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f34257a == j0Var.f34257a && this.f34258b == j0Var.f34258b && kotlin.jvm.internal.o.b(this.f34259c, j0Var.f34259c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        boolean z16 = this.f34257a;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = i16 * 31;
        boolean z17 = this.f34258b;
        int i18 = (i17 + (z17 ? 1 : z17 ? 1 : 0)) * 31;
        List list = this.f34259c;
        return i18 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SupervisorConfig(enable=" + this.f34257a + ", autoCreate=" + this.f34258b + ", lruKillerWhiteList=" + this.f34259c + ")";
    }
}

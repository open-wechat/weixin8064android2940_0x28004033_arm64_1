package com.tencent.mm.plugin.finder.assist;

import wq4.mj6;

/* loaded from: classes5.dex */
public final class k8 {

    /* renamed from: a, reason: collision with root package name */
    public mj6 f96844a;

    /* renamed from: b, reason: collision with root package name */
    public Integer f96845b;

    public k8(mj6 mj6Var, Integer num) {
        this.f96844a = mj6Var;
        this.f96845b = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k8)) {
            return false;
        }
        k8 k8Var = (k8) obj;
        return kotlin.jvm.internal.o.b(this.f96844a, k8Var.f96844a) && kotlin.jvm.internal.o.b(this.f96845b, k8Var.f96845b);
    }

    public int hashCode() {
        mj6 mj6Var = this.f96844a;
        int iHashCode = (mj6Var == null ? 0 : mj6Var.hashCode()) * 31;
        Integer num = this.f96845b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "UserPreviewInfoWrapper(userPreviewInfo=" + this.f96844a + ", requestTime=" + this.f96845b + ')';
    }
}

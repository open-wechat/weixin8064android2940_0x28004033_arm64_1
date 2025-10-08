package com.tencent.mm.plugin.finder.assist;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f97025a;

    /* renamed from: b, reason: collision with root package name */
    public final int f97026b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f97027c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f97028d;

    public r0(long j16, int i16, WeakReference weakReference, Boolean bool, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 1 : i16;
        weakReference = (i17 & 4) != 0 ? null : weakReference;
        bool = (i17 & 8) != 0 ? Boolean.FALSE : bool;
        this.f97025a = j16;
        this.f97026b = i16;
        this.f97027c = weakReference;
        this.f97028d = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f97025a == r0Var.f97025a && this.f97026b == r0Var.f97026b && kotlin.jvm.internal.o.b(this.f97027c, r0Var.f97027c) && kotlin.jvm.internal.o.b(this.f97028d, r0Var.f97028d);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.f97025a) * 31) + Integer.hashCode(this.f97026b)) * 31;
        WeakReference weakReference = this.f97027c;
        int iHashCode2 = (iHashCode + (weakReference == null ? 0 : weakReference.hashCode())) * 31;
        Boolean bool = this.f97028d;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "ClickExtra(feedId=" + this.f97025a + ", topicType=" + this.f97026b + ", contextRef=" + this.f97027c + ", isTopicTag=" + this.f97028d + ')';
    }
}

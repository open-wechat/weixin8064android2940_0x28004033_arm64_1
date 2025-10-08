package com.tencent.mm.plugin.finder.feed;

import wq4.pt0;

/* loaded from: classes2.dex */
public final class z2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f105355a;

    /* renamed from: b, reason: collision with root package name */
    public final long f105356b;

    /* renamed from: c, reason: collision with root package name */
    public final pt0 f105357c;

    public z2(String enterSessionId, long j16, pt0 pt0Var) {
        kotlin.jvm.internal.o.g(enterSessionId, "enterSessionId");
        this.f105355a = enterSessionId;
        this.f105356b = j16;
        this.f105357c = pt0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) obj;
        return kotlin.jvm.internal.o.b(this.f105355a, z2Var.f105355a) && this.f105356b == z2Var.f105356b && kotlin.jvm.internal.o.b(this.f105357c, z2Var.f105357c);
    }

    public int hashCode() {
        int iHashCode = ((this.f105355a.hashCode() * 31) + Long.hashCode(this.f105356b)) * 31;
        pt0 pt0Var = this.f105357c;
        return iHashCode + (pt0Var == null ? 0 : pt0Var.hashCode());
    }

    public String toString() {
        return "FinderCommentTitleBarCacheInfo(enterSessionId=" + this.f105355a + ", requestId=" + this.f105356b + ", titleBarInfo=" + this.f105357c + ')';
    }
}

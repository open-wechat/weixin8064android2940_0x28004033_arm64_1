package com.tencent.mm.plugin.finder.feed.model;

import wq4.rv1;

/* loaded from: classes2.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final rv1 f102013a;

    /* renamed from: b, reason: collision with root package name */
    public final long f102014b;

    public g1(rv1 info, long j16, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 2) != 0 ? System.currentTimeMillis() : j16;
        kotlin.jvm.internal.o.g(info, "info");
        this.f102013a = info;
        this.f102014b = j16;
    }

    public final boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f102014b;
        j1 j1Var = j1.f102216a;
        return jCurrentTimeMillis < ((long) 600000);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return kotlin.jvm.internal.o.b(this.f102013a, g1Var.f102013a) && this.f102014b == g1Var.f102014b;
    }

    public int hashCode() {
        return (this.f102013a.hashCode() * 31) + Long.hashCode(this.f102014b);
    }

    public String toString() {
        return "NoticeInfoCacheItem(info=" + this.f102013a + ", timeStamp=" + this.f102014b + ')';
    }
}

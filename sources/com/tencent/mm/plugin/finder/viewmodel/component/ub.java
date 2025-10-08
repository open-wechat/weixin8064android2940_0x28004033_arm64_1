package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class ub {

    /* renamed from: a, reason: collision with root package name */
    public final long f128004a;

    /* renamed from: b, reason: collision with root package name */
    public long f128005b;

    /* renamed from: c, reason: collision with root package name */
    public int f128006c;

    public ub(long j16, long j17, int i16) {
        this.f128004a = j16;
        this.f128005b = j17;
        this.f128006c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub)) {
            return false;
        }
        ub ubVar = (ub) obj;
        return this.f128004a == ubVar.f128004a && this.f128005b == ubVar.f128005b && this.f128006c == ubVar.f128006c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f128004a) * 31) + Long.hashCode(this.f128005b)) * 31) + Integer.hashCode(this.f128006c);
    }

    public String toString() {
        return "FeedRecord(feedId=" + this.f128004a + ", offset=" + this.f128005b + ", replayCount=" + this.f128006c + ')';
    }
}

package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class ut {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.kr f99034a;

    /* renamed from: b, reason: collision with root package name */
    public long f99035b;

    /* renamed from: c, reason: collision with root package name */
    public long f99036c;

    /* renamed from: d, reason: collision with root package name */
    public int f99037d;

    public ut(com.tencent.mm.plugin.finder.feed.kr krVar, long j16, long j17, long j18, int i16) {
        this.f99034a = krVar;
        this.f99035b = j16;
        this.f99036c = j18;
        this.f99037d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut)) {
            return false;
        }
        ut utVar = (ut) obj;
        return kotlin.jvm.internal.o.b(this.f99034a, utVar.f99034a) && this.f99035b == utVar.f99035b && this.f99036c == utVar.f99036c && this.f99037d == utVar.f99037d;
    }

    public int hashCode() {
        com.tencent.mm.plugin.finder.feed.kr krVar = this.f99034a;
        return ((((((((krVar == null ? 0 : krVar.hashCode()) * 31) + Long.hashCode(this.f99035b)) * 31) + Long.hashCode(0L)) * 31) + Long.hashCode(this.f99036c)) * 31) + Integer.hashCode(this.f99037d);
    }

    public String toString() {
        return "ExposeItem(item=" + this.f99034a + ", feedId=" + this.f99035b + ", sumTimeMs=0, startTimeMs=" + this.f99036c + ", position=" + this.f99037d + ')';
    }
}

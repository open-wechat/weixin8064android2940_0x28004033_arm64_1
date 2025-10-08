package com.tencent.luggage.sdk.customize.impl;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f28842a;

    /* renamed from: b, reason: collision with root package name */
    public final long f28843b;

    public a(int i16, long j16) {
        this.f28842a = i16;
        this.f28843b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28842a == aVar.f28842a && this.f28843b == aVar.f28843b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f28842a) * 31) + Long.hashCode(this.f28843b);
    }

    public String toString() {
        return "LastScan(id=" + this.f28842a + ", timeStamp=" + this.f28843b + ')';
    }
}

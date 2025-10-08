package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class i8 {

    /* renamed from: a, reason: collision with root package name */
    public final int f106973a;

    /* renamed from: b, reason: collision with root package name */
    public final int f106974b;

    /* renamed from: c, reason: collision with root package name */
    public final int f106975c;

    /* renamed from: d, reason: collision with root package name */
    public final long f106976d;

    public i8(int i16, int i17, int i18, long j16) {
        this.f106973a = i16;
        this.f106974b = i17;
        this.f106975c = i18;
        this.f106976d = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i8)) {
            return false;
        }
        i8 i8Var = (i8) obj;
        return this.f106973a == i8Var.f106973a && this.f106974b == i8Var.f106974b && this.f106975c == i8Var.f106975c && this.f106976d == i8Var.f106976d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f106973a) * 31) + Integer.hashCode(this.f106974b)) * 31) + Integer.hashCode(this.f106975c)) * 31) + Long.hashCode(this.f106976d);
    }

    public String toString() {
        return "songId:" + this.f106973a + ", playStatus:" + this.f106974b + ", songVolume:" + this.f106975c + ", songOptVersion:" + this.f106976d;
    }
}

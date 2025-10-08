package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes5.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f90431a;

    /* renamed from: b, reason: collision with root package name */
    public final int f90432b;

    public b0(int i16, int i17) {
        this.f90431a = i16;
        this.f90432b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f90431a == b0Var.f90431a && this.f90432b == b0Var.f90432b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f90431a) * 31) + Integer.hashCode(this.f90432b);
    }

    public String toString() {
        return "AudioInfo(sampleRate=" + this.f90431a + ", channelCount=" + this.f90432b + ')';
    }
}

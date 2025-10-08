package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes3.dex */
public final class d6 {

    /* renamed from: a, reason: collision with root package name */
    public int f110586a;

    /* renamed from: b, reason: collision with root package name */
    public int f110587b;

    public d6(int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? -1 : i16;
        i17 = (i18 & 2) != 0 ? 0 : i17;
        this.f110586a = i16;
        this.f110587b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6)) {
            return false;
        }
        d6 d6Var = (d6) obj;
        return this.f110586a == d6Var.f110586a && this.f110587b == d6Var.f110587b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f110586a) * 31) + Integer.hashCode(this.f110587b);
    }

    public String toString() {
        return "NetSpeedTestResult(testResult=" + this.f110586a + ", avgSpeed=" + this.f110587b + ')';
    }
}

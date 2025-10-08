package com.tencent.mm.ui;

/* loaded from: classes.dex */
public final class pg {

    /* renamed from: a, reason: collision with root package name */
    public final int f196354a;

    /* renamed from: b, reason: collision with root package name */
    public final int f196355b;

    public pg(int i16, int i17) {
        this.f196354a = i16;
        this.f196355b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pg)) {
            return false;
        }
        pg pgVar = (pg) obj;
        return this.f196354a == pgVar.f196354a && this.f196355b == pgVar.f196355b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f196354a) * 31) + Integer.hashCode(this.f196355b);
    }

    public String toString() {
        return "Size(width=" + this.f196354a + ", height=" + this.f196355b + ')';
    }
}

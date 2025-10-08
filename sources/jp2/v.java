package jp2;

import gf5.m4;

/* loaded from: classes5.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f281764a;

    /* renamed from: b, reason: collision with root package name */
    public final m4 f281765b;

    public v(int i16, m4 m4Var) {
        this.f281764a = i16;
        this.f281765b = m4Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f281764a == vVar.f281764a && kotlin.jvm.internal.o.b(this.f281765b, vVar.f281765b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f281764a) * 31;
        m4 m4Var = this.f281765b;
        return iHashCode + (m4Var == null ? 0 : m4Var.hashCode());
    }

    public String toString() {
        return "ViewStatus(measureWidth=" + this.f281764a + ", item=" + this.f281765b + ')';
    }
}

package xa3;

import nt0.kc;

/* loaded from: classes5.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f421931a;

    /* renamed from: b, reason: collision with root package name */
    public final long f421932b = kc.c();

    /* renamed from: c, reason: collision with root package name */
    public int f421933c;

    /* renamed from: d, reason: collision with root package name */
    public int f421934d;

    /* renamed from: e, reason: collision with root package name */
    public int f421935e;

    public l0(int i16) {
        this.f421931a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && this.f421931a == ((l0) obj).f421931a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f421931a);
    }

    public String toString() {
        return "StatRecord(index=" + this.f421931a + ')';
    }
}

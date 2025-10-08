package fk2;

/* loaded from: classes2.dex */
public final class n5 extends h42.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f230504d;

    public n5(int i16) {
        this.f230504d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n5) && this.f230504d == ((n5) obj).f230504d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f230504d);
    }

    public String toString() {
        return "PlayEvent(initPos=" + this.f230504d + ')';
    }
}

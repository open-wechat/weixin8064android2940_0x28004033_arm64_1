package s72;

import wq4.ku1;

/* loaded from: classes2.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final ku1 f353070a;

    /* renamed from: b, reason: collision with root package name */
    public final long f353071b;

    /* renamed from: c, reason: collision with root package name */
    public final int f353072c;

    public k1(ku1 msg, long j16, int i16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f353070a = msg;
        this.f353071b = j16;
        this.f353072c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return kotlin.jvm.internal.o.b(this.f353070a, k1Var.f353070a) && this.f353071b == k1Var.f353071b && this.f353072c == k1Var.f353072c;
    }

    public int hashCode() {
        return (((this.f353070a.hashCode() * 31) + Long.hashCode(this.f353071b)) * 31) + Integer.hashCode(this.f353072c);
    }

    public String toString() {
        return "FinderLiveMsgWrapper(msg=" + this.f353070a + ", time=" + this.f353071b + ", length=" + this.f353072c + ')';
    }
}

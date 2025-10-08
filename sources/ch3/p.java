package ch3;

import wq4.n65;

/* loaded from: classes5.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final n65 f23864a;

    /* renamed from: b, reason: collision with root package name */
    public final e f23865b;

    public p(n65 member, e state) {
        kotlin.jvm.internal.o.g(member, "member");
        kotlin.jvm.internal.o.g(state, "state");
        this.f23864a = member;
        this.f23865b = state;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f23864a, pVar.f23864a) && this.f23865b == pVar.f23865b;
    }

    public int hashCode() {
        return (this.f23864a.hashCode() * 31) + this.f23865b.hashCode();
    }

    public String toString() {
        return "LatestChangeStat(member=" + this.f23864a + ", state=" + this.f23865b + ')';
    }
}

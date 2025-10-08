package qn2;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f338172a;

    /* renamed from: b, reason: collision with root package name */
    public final long f338173b;

    /* renamed from: c, reason: collision with root package name */
    public final b f338174c;

    public a(long j16, long j17, b button) {
        o.g(button, "button");
        this.f338172a = j16;
        this.f338173b = j17;
        this.f338174c = button;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f338172a == aVar.f338172a && this.f338173b == aVar.f338173b && this.f338174c == aVar.f338174c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f338172a) * 31) + Long.hashCode(this.f338173b)) * 31) + this.f338174c.hashCode();
    }

    public String toString() {
        return "AnimationData(animateDuration=" + this.f338172a + ", reverseDelay=" + this.f338173b + ", button=" + this.f338174c + ')';
    }
}

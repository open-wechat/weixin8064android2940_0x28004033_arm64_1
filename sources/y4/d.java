package y4;

import java.util.List;

/* loaded from: classes14.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f429417a;

    /* renamed from: b, reason: collision with root package name */
    public final long f429418b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f429419c;

    /* renamed from: d, reason: collision with root package name */
    public final List f429420d;

    public d(long j16, long j17, boolean z16, List states) {
        kotlin.jvm.internal.o.g(states, "states");
        this.f429417a = j16;
        this.f429418b = j17;
        this.f429419c = z16;
        this.f429420d = states;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type androidx.metrics.performance.FrameData");
        d dVar = (d) obj;
        return this.f429417a == dVar.f429417a && this.f429418b == dVar.f429418b && this.f429419c == dVar.f429419c && kotlin.jvm.internal.o.b(this.f429420d, dVar.f429420d);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f429417a) * 31) + Long.hashCode(this.f429418b)) * 31) + Boolean.hashCode(this.f429419c)) * 31) + this.f429420d.hashCode();
    }
}

package nq4;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f313349a;

    /* renamed from: b, reason: collision with root package name */
    public final int f313350b;

    /* renamed from: c, reason: collision with root package name */
    public final int f313351c;

    /* renamed from: d, reason: collision with root package name */
    public final int f313352d;

    /* renamed from: e, reason: collision with root package name */
    public final int f313353e;

    public b(String content, int i16, int i17, int i18, int i19) {
        o.g(content, "content");
        this.f313349a = content;
        this.f313350b = i16;
        this.f313351c = i17;
        this.f313352d = i18;
        this.f313353e = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f313349a, bVar.f313349a) && this.f313350b == bVar.f313350b && this.f313351c == bVar.f313351c && this.f313352d == bVar.f313352d && this.f313353e == bVar.f313353e;
    }

    public int hashCode() {
        return (((((((this.f313349a.hashCode() * 31) + Integer.hashCode(this.f313350b)) * 31) + Integer.hashCode(this.f313351c)) * 31) + Integer.hashCode(this.f313352d)) * 31) + Integer.hashCode(this.f313353e);
    }

    public String toString() {
        return "WeTypeFullTextGuide(content=" + this.f313349a + ", interval=" + this.f313350b + ", maxTime=" + this.f313351c + ", aliveTime=" + this.f313352d + ", exitCondition=" + this.f313353e + ')';
    }
}

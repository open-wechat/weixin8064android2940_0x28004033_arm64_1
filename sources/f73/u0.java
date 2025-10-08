package f73;

import xm2.ha;

/* loaded from: classes5.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final ha f226564a;

    /* renamed from: b, reason: collision with root package name */
    public final String f226565b;

    public u0(ha mediaSource, String action) {
        kotlin.jvm.internal.o.g(mediaSource, "mediaSource");
        kotlin.jvm.internal.o.g(action, "action");
        this.f226564a = mediaSource;
        this.f226565b = action;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return kotlin.jvm.internal.o.b(this.f226564a, u0Var.f226564a) && kotlin.jvm.internal.o.b(this.f226565b, u0Var.f226565b);
    }

    public int hashCode() {
        return (this.f226564a.hashCode() * 31) + this.f226565b.hashCode();
    }

    public String toString() {
        return "PlayFeed(mediaSource=" + this.f226564a + ", action=" + this.f226565b + ')';
    }
}

package mq0;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public x3.d f306240a;

    /* renamed from: b, reason: collision with root package name */
    public final int f306241b;

    public j(x3.d insets, int i16) {
        o.g(insets, "insets");
        this.f306240a = insets;
        this.f306241b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return o.b(this.f306240a, jVar.f306240a) && this.f306241b == jVar.f306241b;
    }

    public int hashCode() {
        return (this.f306240a.hashCode() * 31) + Integer.hashCode(this.f306241b);
    }

    public String toString() {
        return "TimelineUIStyle(insets=" + this.f306240a + ", storylineHeight=" + this.f306241b + ')';
    }
}

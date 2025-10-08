package qe0;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f335891a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f335892b;

    public j(int i16, Bundle extra) {
        kotlin.jvm.internal.o.g(extra, "extra");
        this.f335891a = i16;
        this.f335892b = extra;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f335891a == jVar.f335891a && kotlin.jvm.internal.o.b(this.f335892b, jVar.f335892b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f335891a) * 31) + this.f335892b.hashCode();
    }

    public String toString() {
        return "EditEvent(eventType=" + this.f335891a + ", extra=" + this.f335892b + ')';
    }
}

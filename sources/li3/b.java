package li3;

import android.os.Bundle;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f298291a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f298292b;

    public b(int i16, Bundle bundle) {
        this.f298291a = i16;
        this.f298292b = bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f298291a == bVar.f298291a && o.b(this.f298292b, bVar.f298292b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f298291a) * 31;
        Bundle bundle = this.f298292b;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "EventState(event=" + this.f298291a + ", extra=" + this.f298292b + ')';
    }
}

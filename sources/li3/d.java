package li3;

import android.os.Bundle;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f298298a;

    /* renamed from: b, reason: collision with root package name */
    public final int f298299b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f298300c;

    public d(int i16, int i17, Bundle bundle) {
        this.f298298a = i16;
        this.f298299b = i17;
        this.f298300c = bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f298298a == dVar.f298298a && this.f298299b == dVar.f298299b && o.b(this.f298300c, dVar.f298300c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f298298a) * 31) + Integer.hashCode(this.f298299b)) * 31;
        Bundle bundle = this.f298300c;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "ViewState(type=" + this.f298298a + ", visible=" + this.f298299b + ", extra=" + this.f298300c + ')';
    }
}

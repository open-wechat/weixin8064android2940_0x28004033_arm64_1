package y62;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class n5 {

    /* renamed from: a, reason: collision with root package name */
    public final o5 f431317a;

    /* renamed from: b, reason: collision with root package name */
    public final ld2.g1 f431318b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f431319c;

    public n5(o5 type, ld2.g1 gift, Bundle bundle) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(gift, "gift");
        this.f431317a = type;
        this.f431318b = gift;
        this.f431319c = bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n5)) {
            return false;
        }
        n5 n5Var = (n5) obj;
        return this.f431317a == n5Var.f431317a && kotlin.jvm.internal.o.b(this.f431318b, n5Var.f431318b) && kotlin.jvm.internal.o.b(this.f431319c, n5Var.f431319c);
    }

    public int hashCode() {
        int iHashCode = ((this.f431317a.hashCode() * 31) + this.f431318b.hashCode()) * 31;
        Bundle bundle = this.f431319c;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return " type = " + this.f431317a + ", giftId = " + this.f431318b.f297640r;
    }
}

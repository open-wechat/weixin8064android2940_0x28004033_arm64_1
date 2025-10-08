package nk0;

import io.flutter.embedding.android.KeyboardMap;
import oh5.h0;

/* loaded from: classes8.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final String f312480a;

    /* renamed from: b, reason: collision with root package name */
    public final String f312481b;

    public r(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f312480a = appId;
        int iHashCode = hashCode();
        wk5.a.a(16);
        this.f312481b = h0.b(iHashCode & KeyboardMap.kValueMask, 16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && kotlin.jvm.internal.o.b(this.f312480a, ((r) obj).f312480a);
    }

    public int hashCode() {
        return this.f312480a.hashCode();
    }

    public String toString() {
        return "MagicSclAppContext(appId=" + this.f312480a + ')';
    }
}

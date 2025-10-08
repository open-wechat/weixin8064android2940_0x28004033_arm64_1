package b25;

/* loaded from: classes3.dex */
public final class n0 implements a25.m {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11418a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11419b;

    public n0(boolean z16, String str, String str2) {
        this.f11418a = z16;
        this.f11419b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f11418a == n0Var.f11418a && kotlin.jvm.internal.o.b("", "") && kotlin.jvm.internal.o.b(this.f11419b, n0Var.f11419b);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f11418a) * 31) + 0) * 31;
        String str = this.f11419b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "TranslateData(isTranslated=" + this.f11418a + ", translatedRawPath=, translatedRetPath=" + this.f11419b + ')';
    }
}

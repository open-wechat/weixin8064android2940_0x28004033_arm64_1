package ej;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f221723a;

    /* renamed from: b, reason: collision with root package name */
    public final int f221724b;

    public k(boolean z16, int i16) {
        this.f221723a = z16;
        this.f221724b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f221723a == kVar.f221723a && this.f221724b == kVar.f221724b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f221723a) * 31) + Integer.hashCode(this.f221724b);
    }

    public String toString() {
        return "AdExptInfo(open=" + this.f221723a + ", groupId=" + this.f221724b + ')';
    }
}

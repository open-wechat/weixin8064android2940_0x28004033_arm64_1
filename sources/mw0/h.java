package mw0;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f307367a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f307368b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f307369c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f307370d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f307371e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f307372f;

    public h(boolean z16, boolean z17) {
        this.f307367a = z16;
        this.f307368b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f307367a == hVar.f307367a && this.f307368b == hVar.f307368b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f307367a) * 31) + Boolean.hashCode(this.f307368b);
    }

    public String toString() {
        return "SubscribeStatusResult(isSubscribed=" + this.f307367a + ", isSwitchOpened=" + this.f307368b + ')';
    }
}

package s65;

/* loaded from: classes2.dex */
public final class q3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f352588a;

    /* renamed from: b, reason: collision with root package name */
    public int f352589b;

    /* renamed from: d, reason: collision with root package name */
    public Object f352591d;

    /* renamed from: e, reason: collision with root package name */
    public Object f352592e;

    /* renamed from: h, reason: collision with root package name */
    public int f352595h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f352596i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f352597j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f352598k;

    /* renamed from: l, reason: collision with root package name */
    public int f352599l;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f352590c = "";

    /* renamed from: f, reason: collision with root package name */
    public boolean f352593f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f352594g = true;

    public q3(int i16) {
        this.f352588a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q3) && this.f352588a == ((q3) obj).f352588a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f352588a);
    }

    public String toString() {
        return "(actionType=" + this.f352588a + ", reasonType=" + this.f352589b + ", extra=" + this.f352591d + ", hasAnyMore=" + this.f352593f + ", isAnim=" + this.f352594g + ", remainSize=" + this.f352595h + " isFooterVisible=" + this.f352596i + ",extraData=" + this.f352592e + ')';
    }
}

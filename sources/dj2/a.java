package dj2;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f211909a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f211910b;

    /* renamed from: c, reason: collision with root package name */
    public final int f211911c;

    public a(boolean z16, boolean z17, int i16) {
        this.f211909a = z16;
        this.f211910b = z17;
        this.f211911c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f211909a == aVar.f211909a && this.f211910b == aVar.f211910b && this.f211911c == aVar.f211911c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f211909a) * 31) + Boolean.hashCode(this.f211910b)) * 31) + Integer.hashCode(this.f211911c);
    }

    public String toString() {
        return "FirstBufferingConfig(onEnterPreload=" + this.f211909a + ", onFetchDonePreload=" + this.f211910b + ", preloadStage=" + this.f211911c + ')';
    }
}

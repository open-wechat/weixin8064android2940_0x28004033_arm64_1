package xl3;

/* loaded from: classes9.dex */
public final class e extends g {

    /* renamed from: a, reason: collision with root package name */
    public final long f424708a;

    /* renamed from: b, reason: collision with root package name */
    public final int f424709b;

    public e(long j16, int i16) {
        super(null);
        this.f424708a = j16;
        this.f424709b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f424708a == eVar.f424708a && this.f424709b == eVar.f424709b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f424708a) * 31) + Integer.hashCode(this.f424709b);
    }

    public String toString() {
        return "onNewState(id=" + this.f424708a + ", uiState=" + this.f424709b + ')';
    }
}

package k80;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f287110a;

    /* renamed from: b, reason: collision with root package name */
    public final int f287111b;

    public e(boolean z16, int i16) {
        this.f287110a = z16;
        this.f287111b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f287110a == eVar.f287110a && this.f287111b == eVar.f287111b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f287110a) * 31) + Integer.hashCode(this.f287111b);
    }

    public String toString() {
        return "RemuxResult(result=" + this.f287110a + ", errCode=" + this.f287111b + ')';
    }
}

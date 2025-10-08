package pp2;

/* loaded from: classes4.dex */
public final class ea {

    /* renamed from: a, reason: collision with root package name */
    public final long f329431a;

    /* renamed from: b, reason: collision with root package name */
    public int f329432b;

    /* renamed from: c, reason: collision with root package name */
    public int f329433c;

    /* renamed from: d, reason: collision with root package name */
    public String f329434d;

    /* renamed from: e, reason: collision with root package name */
    public String f329435e;

    public ea(long j16) {
        this.f329431a = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ea) && this.f329431a == ((ea) obj).f329431a;
    }

    public int hashCode() {
        return Long.hashCode(this.f329431a);
    }

    public String toString() {
        return "TriggerInfo(localId=" + this.f329431a + ')';
    }
}

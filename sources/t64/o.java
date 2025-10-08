package t64;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final long f361814a;

    /* renamed from: b, reason: collision with root package name */
    public final long f361815b;

    /* renamed from: c, reason: collision with root package name */
    public final long f361816c;

    /* renamed from: d, reason: collision with root package name */
    public final long f361817d;

    public o(long j16, long j17, long j18, long j19) {
        this.f361814a = j16;
        this.f361815b = j17;
        this.f361816c = j18;
        this.f361817d = j19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f361814a == oVar.f361814a && this.f361815b == oVar.f361815b && this.f361816c == oVar.f361816c && this.f361817d == oVar.f361817d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f361814a) * 31) + Long.hashCode(this.f361815b)) * 31) + Long.hashCode(this.f361816c)) * 31) + Long.hashCode(this.f361817d);
    }

    public String toString() {
        return "Stat(progress=" + this.f361814a + ", totalLength=" + this.f361815b + ", moovOffset=" + this.f361816c + ", moovLength=" + this.f361817d + ')';
    }
}

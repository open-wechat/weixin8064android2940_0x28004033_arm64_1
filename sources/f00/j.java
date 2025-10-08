package f00;

/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public int f224764a;

    /* renamed from: b, reason: collision with root package name */
    public final long f224765b;

    /* renamed from: c, reason: collision with root package name */
    public final long f224766c;

    public j(int i16, long j16, long j17) {
        this.f224764a = i16;
        this.f224765b = j16;
        this.f224766c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f224764a == jVar.f224764a && this.f224765b == jVar.f224765b && this.f224766c == jVar.f224766c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f224764a) * 31) + Long.hashCode(this.f224765b)) * 31) + Long.hashCode(this.f224766c);
    }

    public String toString() {
        return "RecordFileState(status=" + this.f224764a + ", offset=" + this.f224765b + ", totalLen=" + this.f224766c + ')';
    }
}

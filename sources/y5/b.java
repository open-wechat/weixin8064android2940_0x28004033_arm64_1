package y5;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f429977a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f429978b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f429979c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f429980d;

    public b(boolean z16, boolean z17, boolean z18, boolean z19) {
        this.f429977a = z16;
        this.f429978b = z17;
        this.f429979c = z18;
        this.f429980d = z19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f429977a == bVar.f429977a && this.f429978b == bVar.f429978b && this.f429979c == bVar.f429979c && this.f429980d == bVar.f429980d;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    public int hashCode() {
        boolean z16 = this.f429978b;
        ?? r16 = this.f429977a;
        int i16 = r16;
        if (z16) {
            i16 = r16 + 16;
        }
        int i17 = i16;
        if (this.f429979c) {
            i17 = i16 + 256;
        }
        return this.f429980d ? i17 + 4096 : i17;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f429977a), Boolean.valueOf(this.f429978b), Boolean.valueOf(this.f429979c), Boolean.valueOf(this.f429980d));
    }
}

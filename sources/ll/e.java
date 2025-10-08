package ll;

/* loaded from: classes5.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public int f298649a;

    /* renamed from: b, reason: collision with root package name */
    public int f298650b;

    /* renamed from: c, reason: collision with root package name */
    public int f298651c;

    public e(int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 1) != 0 ? 0 : i16;
        i17 = (i19 & 2) != 0 ? 0 : i17;
        i18 = (i19 & 4) != 0 ? 0 : i18;
        this.f298649a = i16;
        this.f298650b = i17;
        this.f298651c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f298649a == eVar.f298649a && this.f298650b == eVar.f298650b && this.f298651c == eVar.f298651c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f298649a) * 31) + Integer.hashCode(this.f298650b)) * 31) + Integer.hashCode(this.f298651c);
    }

    public String toString() {
        return "C2CMediaInfo(c2CDirCount=" + this.f298649a + ", c2cFileCount=" + this.f298650b + ", c2cEmptyCount=" + this.f298651c + ')';
    }
}

package od2;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public int f318648a;

    /* renamed from: b, reason: collision with root package name */
    public int f318649b;

    public w(int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? -1 : i16;
        i17 = (i18 & 2) != 0 ? -1 : i17;
        this.f318648a = i16;
        this.f318649b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f318648a == wVar.f318648a && this.f318649b == wVar.f318649b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f318648a) * 31) + Integer.hashCode(this.f318649b);
    }

    public String toString() {
        return "SpanIndex(start=" + this.f318648a + ", end=" + this.f318649b + ')';
    }
}

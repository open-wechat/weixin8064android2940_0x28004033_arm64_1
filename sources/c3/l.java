package c3;

/* loaded from: classes12.dex */
public final class l {

    /* renamed from: f, reason: collision with root package name */
    public static final l f19305f = new l(false, 0, true, 1, 1, null);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f19306a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19307b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f19308c;

    /* renamed from: d, reason: collision with root package name */
    public final int f19309d;

    /* renamed from: e, reason: collision with root package name */
    public final int f19310e;

    public l(boolean z16, int i16, boolean z17, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this.f19306a = z16;
        this.f19307b = i16;
        this.f19308c = z17;
        this.f19309d = i17;
        this.f19310e = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f19306a != lVar.f19306a) {
            return false;
        }
        if (!(this.f19307b == lVar.f19307b) || this.f19308c != lVar.f19308c) {
            return false;
        }
        if (this.f19309d == lVar.f19309d) {
            return this.f19310e == lVar.f19310e;
        }
        return false;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f19306a) * 31) + Integer.hashCode(this.f19307b)) * 31) + Boolean.hashCode(this.f19308c)) * 31) + Integer.hashCode(this.f19309d)) * 31) + Integer.hashCode(this.f19310e);
    }

    public String toString() {
        return "ImeOptions(singleLine=" + this.f19306a + ", capitalization=" + ((Object) r.a(this.f19307b)) + ", autoCorrect=" + this.f19308c + ", keyboardType=" + ((Object) s.a(this.f19309d)) + ", imeAction=" + ((Object) k.a(this.f19310e)) + ')';
    }
}

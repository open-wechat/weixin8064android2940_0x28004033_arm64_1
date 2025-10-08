package sf2;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f355314a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f355315b;

    /* renamed from: c, reason: collision with root package name */
    public final int f355316c;

    /* renamed from: d, reason: collision with root package name */
    public final f f355317d;

    public e(boolean z16, boolean z17, int i16, f loadParams) {
        kotlin.jvm.internal.o.g(loadParams, "loadParams");
        this.f355314a = z16;
        this.f355315b = z17;
        this.f355316c = i16;
        this.f355317d = loadParams;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f355314a == eVar.f355314a && this.f355315b == eVar.f355315b && this.f355316c == eVar.f355316c && kotlin.jvm.internal.o.b(this.f355317d, eVar.f355317d);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f355314a) * 31) + Boolean.hashCode(this.f355315b)) * 31) + Integer.hashCode(this.f355316c)) * 31) + this.f355317d.hashCode();
    }

    public String toString() {
        return "LoadLife(hitPreloadStart=" + this.f355314a + ", hitPreloadComplete=" + this.f355315b + ", loadFailReason=" + this.f355316c + ", loadParams=" + this.f355317d + ')';
    }
}

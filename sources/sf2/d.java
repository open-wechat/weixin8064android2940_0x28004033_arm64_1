package sf2;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f355298a;

    /* renamed from: b, reason: collision with root package name */
    public int f355299b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f355300c;

    /* renamed from: d, reason: collision with root package name */
    public final e f355301d;

    /* renamed from: e, reason: collision with root package name */
    public final e f355302e;

    /* renamed from: f, reason: collision with root package name */
    public final e f355303f;

    public d(int i16, int i17, boolean z16, e preRenderLife, e oneStagePreload, e twoStagePreload) {
        kotlin.jvm.internal.o.g(preRenderLife, "preRenderLife");
        kotlin.jvm.internal.o.g(oneStagePreload, "oneStagePreload");
        kotlin.jvm.internal.o.g(twoStagePreload, "twoStagePreload");
        this.f355298a = i16;
        this.f355299b = i17;
        this.f355300c = z16;
        this.f355301d = preRenderLife;
        this.f355302e = oneStagePreload;
        this.f355303f = twoStagePreload;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f355298a == dVar.f355298a && this.f355299b == dVar.f355299b && this.f355300c == dVar.f355300c && kotlin.jvm.internal.o.b(this.f355301d, dVar.f355301d) && kotlin.jvm.internal.o.b(this.f355302e, dVar.f355302e) && kotlin.jvm.internal.o.b(this.f355303f, dVar.f355303f);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f355298a) * 31) + Integer.hashCode(this.f355299b)) * 31) + Boolean.hashCode(this.f355300c)) * 31) + this.f355301d.hashCode()) * 31) + this.f355302e.hashCode()) * 31) + this.f355303f.hashCode();
    }

    public String toString() {
        return "ContextInStream(position=" + this.f355298a + ", curScrollDirection=" + this.f355299b + ", isComeToPreRender=" + this.f355300c + ", preRenderLife=" + this.f355301d + ", oneStagePreload=" + this.f355302e + ", twoStagePreload=" + this.f355303f + ')';
    }
}

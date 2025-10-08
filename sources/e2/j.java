package e2;

/* loaded from: classes12.dex */
public final class j extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217865c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217866d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217867e;

    /* renamed from: f, reason: collision with root package name */
    public final float f217868f;

    /* renamed from: g, reason: collision with root package name */
    public final float f217869g;

    /* renamed from: h, reason: collision with root package name */
    public final float f217870h;

    public j(float f16, float f17, float f18, float f19, float f26, float f27) {
        super(true, false, 2, null);
        this.f217865c = f16;
        this.f217866d = f17;
        this.f217867e = f18;
        this.f217868f = f19;
        this.f217869g = f26;
        this.f217870h = f27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217865c), Float.valueOf(jVar.f217865c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217866d), Float.valueOf(jVar.f217866d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217867e), Float.valueOf(jVar.f217867e)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217868f), Float.valueOf(jVar.f217868f)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217869g), Float.valueOf(jVar.f217869g)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217870h), Float.valueOf(jVar.f217870h));
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.f217865c) * 31) + Float.hashCode(this.f217866d)) * 31) + Float.hashCode(this.f217867e)) * 31) + Float.hashCode(this.f217868f)) * 31) + Float.hashCode(this.f217869g)) * 31) + Float.hashCode(this.f217870h);
    }

    public String toString() {
        return "CurveTo(x1=" + this.f217865c + ", y1=" + this.f217866d + ", x2=" + this.f217867e + ", y2=" + this.f217868f + ", x3=" + this.f217869g + ", y3=" + this.f217870h + ')';
    }
}

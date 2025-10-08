package eb5;

/* loaded from: classes14.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final long f220288a;

    /* renamed from: b, reason: collision with root package name */
    public final long f220289b;

    /* renamed from: c, reason: collision with root package name */
    public final long f220290c;

    /* renamed from: d, reason: collision with root package name */
    public final int f220291d;

    /* renamed from: e, reason: collision with root package name */
    public final db5.n f220292e;

    /* renamed from: f, reason: collision with root package name */
    public final db5.b f220293f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f220294g;

    /* renamed from: h, reason: collision with root package name */
    public final db5.e0 f220295h;

    /* renamed from: i, reason: collision with root package name */
    public final db5.h0 f220296i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f220297j;

    /* renamed from: k, reason: collision with root package name */
    public final float f220298k;

    /* renamed from: l, reason: collision with root package name */
    public final db5.f f220299l;

    public n(long j16, long j17, long j18, int i16, db5.n contentScale, db5.b alignment, boolean z16, db5.e0 e0Var, db5.h0 scalesCalculator, boolean z17, float f16, db5.f containerWhitespace, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        kotlin.jvm.internal.o.g(scalesCalculator, "scalesCalculator");
        kotlin.jvm.internal.o.g(containerWhitespace, "containerWhitespace");
        this.f220288a = j16;
        this.f220289b = j17;
        this.f220290c = j18;
        this.f220291d = i16;
        this.f220292e = contentScale;
        this.f220293f = alignment;
        this.f220294g = z16;
        this.f220295h = e0Var;
        this.f220296i = scalesCalculator;
        this.f220297j = z17;
        this.f220298k = f16;
        this.f220299l = containerWhitespace;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return wa5.g.a(this.f220288a, nVar.f220288a) && wa5.g.a(this.f220289b, nVar.f220289b) && wa5.g.a(this.f220290c, nVar.f220290c) && this.f220291d == nVar.f220291d && kotlin.jvm.internal.o.b(this.f220292e, nVar.f220292e) && kotlin.jvm.internal.o.b(this.f220293f, nVar.f220293f) && this.f220294g == nVar.f220294g && kotlin.jvm.internal.o.b(this.f220295h, nVar.f220295h) && kotlin.jvm.internal.o.b(this.f220296i, nVar.f220296i) && this.f220297j == nVar.f220297j && Float.compare(this.f220298k, nVar.f220298k) == 0 && kotlin.jvm.internal.o.b(this.f220299l, nVar.f220299l);
    }

    public int hashCode() {
        int i16 = wa5.g.f390239c;
        int iHashCode = ((((((((((((Long.hashCode(this.f220288a) * 31) + Long.hashCode(this.f220289b)) * 31) + Long.hashCode(this.f220290c)) * 31) + Integer.hashCode(this.f220291d)) * 31) + this.f220292e.hashCode()) * 31) + this.f220293f.hashCode()) * 31) + Boolean.hashCode(this.f220294g)) * 31;
        db5.e0 e0Var = this.f220295h;
        return ((((((((iHashCode + (e0Var == null ? 0 : e0Var.hashCode())) * 31) + this.f220296i.hashCode()) * 31) + Boolean.hashCode(this.f220297j)) * 31) + Float.hashCode(this.f220298k)) * 31) + this.f220299l.hashCode();
    }

    public String toString() {
        return "ResetParams(containerSize=" + ((Object) wa5.g.c(this.f220288a)) + ", contentSize=" + ((Object) wa5.g.c(this.f220289b)) + ", contentOriginSize=" + ((Object) wa5.g.c(this.f220290c)) + ", rotation=" + this.f220291d + ", contentScale=" + this.f220292e + ", alignment=" + this.f220293f + ", rtlLayoutDirection=" + this.f220294g + ", readMode=" + this.f220295h + ", scalesCalculator=" + this.f220296i + ", limitOffsetWithinBaseVisibleRect=" + this.f220297j + ", containerWhitespaceMultiple=" + this.f220298k + ", containerWhitespace=" + this.f220299l + ')';
    }
}

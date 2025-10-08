package b2;

/* loaded from: classes12.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final double f11215a;

    /* renamed from: b, reason: collision with root package name */
    public final double f11216b;

    /* renamed from: c, reason: collision with root package name */
    public final double f11217c;

    /* renamed from: d, reason: collision with root package name */
    public final double f11218d;

    /* renamed from: e, reason: collision with root package name */
    public final double f11219e;

    /* renamed from: f, reason: collision with root package name */
    public final double f11220f;

    /* renamed from: g, reason: collision with root package name */
    public final double f11221g;

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0080, code lost:
    
        if ((r17 == 0.0d) == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public z(double r17, double r19, double r21, double r23, double r25, double r27, double r29, int r31, kotlin.jvm.internal.i r32) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.z.<init>(double, double, double, double, double, double, double, int, kotlin.jvm.internal.i):void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.o.b(Double.valueOf(this.f11215a), Double.valueOf(zVar.f11215a)) && kotlin.jvm.internal.o.b(Double.valueOf(this.f11216b), Double.valueOf(zVar.f11216b)) && kotlin.jvm.internal.o.b(Double.valueOf(this.f11217c), Double.valueOf(zVar.f11217c)) && kotlin.jvm.internal.o.b(Double.valueOf(this.f11218d), Double.valueOf(zVar.f11218d)) && kotlin.jvm.internal.o.b(Double.valueOf(this.f11219e), Double.valueOf(zVar.f11219e)) && kotlin.jvm.internal.o.b(Double.valueOf(this.f11220f), Double.valueOf(zVar.f11220f)) && kotlin.jvm.internal.o.b(Double.valueOf(this.f11221g), Double.valueOf(zVar.f11221g));
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.f11215a) * 31) + Double.hashCode(this.f11216b)) * 31) + Double.hashCode(this.f11217c)) * 31) + Double.hashCode(this.f11218d)) * 31) + Double.hashCode(this.f11219e)) * 31) + Double.hashCode(this.f11220f)) * 31) + Double.hashCode(this.f11221g);
    }

    public String toString() {
        return "TransferParameters(gamma=" + this.f11215a + ", a=" + this.f11216b + ", b=" + this.f11217c + ", c=" + this.f11218d + ", d=" + this.f11219e + ", e=" + this.f11220f + ", f=" + this.f11221g + ')';
    }
}

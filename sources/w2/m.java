package w2;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final l f388570a;

    /* renamed from: b, reason: collision with root package name */
    public final int f388571b;

    /* renamed from: c, reason: collision with root package name */
    public final int f388572c;

    /* renamed from: d, reason: collision with root package name */
    public final int f388573d;

    /* renamed from: e, reason: collision with root package name */
    public final int f388574e;

    /* renamed from: f, reason: collision with root package name */
    public final float f388575f;

    /* renamed from: g, reason: collision with root package name */
    public final float f388576g;

    public m(l paragraph, int i16, int i17, int i18, int i19, float f16, float f17) {
        kotlin.jvm.internal.o.g(paragraph, "paragraph");
        this.f388570a = paragraph;
        this.f388571b = i16;
        this.f388572c = i17;
        this.f388573d = i18;
        this.f388574e = i19;
        this.f388575f = f16;
        this.f388576g = f17;
    }

    public final z1.g a(z1.g gVar) {
        kotlin.jvm.internal.o.g(gVar, "<this>");
        return gVar.d(z1.f.a(0.0f, this.f388575f));
    }

    public final int b(int i16) {
        int i17 = this.f388572c;
        int i18 = this.f388571b;
        return ji5.p.f(i16, i18, i17) - i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f388570a, mVar.f388570a) && this.f388571b == mVar.f388571b && this.f388572c == mVar.f388572c && this.f388573d == mVar.f388573d && this.f388574e == mVar.f388574e && kotlin.jvm.internal.o.b(Float.valueOf(this.f388575f), Float.valueOf(mVar.f388575f)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f388576g), Float.valueOf(mVar.f388576g));
    }

    public int hashCode() {
        return (((((((((((this.f388570a.hashCode() * 31) + Integer.hashCode(this.f388571b)) * 31) + Integer.hashCode(this.f388572c)) * 31) + Integer.hashCode(this.f388573d)) * 31) + Integer.hashCode(this.f388574e)) * 31) + Float.hashCode(this.f388575f)) * 31) + Float.hashCode(this.f388576g);
    }

    public String toString() {
        return "ParagraphInfo(paragraph=" + this.f388570a + ", startIndex=" + this.f388571b + ", endIndex=" + this.f388572c + ", startLineIndex=" + this.f388573d + ", endLineIndex=" + this.f388574e + ", top=" + this.f388575f + ", bottom=" + this.f388576g + ')';
    }
}

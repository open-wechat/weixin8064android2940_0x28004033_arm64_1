package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class d implements CharSequence {

    /* renamed from: d */
    public final String f388478d;

    /* renamed from: e */
    public final List f388479e;

    /* renamed from: f */
    public final List f388480f;

    /* renamed from: g */
    public final List f388481g;

    public d(String text, List spanStyles, List paragraphStyles, List annotations) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(spanStyles, "spanStyles");
        kotlin.jvm.internal.o.g(paragraphStyles, "paragraphStyles");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        this.f388478d = text;
        this.f388479e = spanStyles;
        this.f388480f = paragraphStyles;
        this.f388481g = annotations;
        int size = paragraphStyles.size();
        int i16 = -1;
        int i17 = 0;
        while (i17 < size) {
            c cVar = (c) paragraphStyles.get(i17);
            if (!(cVar.f388473b >= i16)) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
            }
            int length = this.f388478d.length();
            int i18 = cVar.f388474c;
            if (!(i18 <= length)) {
                throw new IllegalArgumentException(("ParagraphStyle range [" + cVar.f388473b + ", " + i18 + ") is out of boundary").toString());
            }
            i17++;
            i16 = i18;
        }
    }

    public final d a(d other) {
        kotlin.jvm.internal.o.g(other, "other");
        b bVar = new b(this);
        bVar.b(other);
        return bVar.e();
    }

    @Override // java.lang.CharSequence
    /* renamed from: b */
    public d subSequence(int i16, int i17) {
        if (!(i16 <= i17)) {
            throw new IllegalArgumentException(("start (" + i16 + ") should be less or equal to end (" + i17 + ')').toString());
        }
        String str = this.f388478d;
        if (i16 == 0 && i17 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i16, i17);
        kotlin.jvm.internal.o.f(strSubstring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        return new d(strSubstring, e.a(this.f388479e, i16, i17), e.a(this.f388480f, i16, i17), e.a(this.f388481g, i16, i17));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i16) {
        return this.f388478d.charAt(i16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f388478d, dVar.f388478d) && kotlin.jvm.internal.o.b(this.f388479e, dVar.f388479e) && kotlin.jvm.internal.o.b(this.f388480f, dVar.f388480f) && kotlin.jvm.internal.o.b(this.f388481g, dVar.f388481g);
    }

    public int hashCode() {
        return (((((this.f388478d.hashCode() * 31) + this.f388479e.hashCode()) * 31) + this.f388480f.hashCode()) * 31) + this.f388481g.hashCode();
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f388478d.length();
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f388478d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(String text, List spanStyles, List paragraphStyles, int i16, kotlin.jvm.internal.i iVar) {
        int i17 = i16 & 2;
        ph5.p0 p0Var = ph5.p0.f327427d;
        spanStyles = i17 != 0 ? p0Var : spanStyles;
        paragraphStyles = (i16 & 4) != 0 ? p0Var : paragraphStyles;
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(spanStyles, "spanStyles");
        kotlin.jvm.internal.o.g(paragraphStyles, "paragraphStyles");
        this(text, spanStyles, paragraphStyles, p0Var);
    }
}

package c3;

import w2.m1;
import w2.n1;

/* loaded from: classes12.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final w f19285a;

    /* renamed from: b, reason: collision with root package name */
    public int f19286b;

    /* renamed from: c, reason: collision with root package name */
    public int f19287c;

    /* renamed from: d, reason: collision with root package name */
    public int f19288d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f19289e = -1;

    public f(w2.d dVar, long j16, kotlin.jvm.internal.i iVar) {
        this.f19285a = new w(dVar.f388478d);
        this.f19286b = m1.f(j16);
        this.f19287c = m1.e(j16);
        int iF = m1.f(j16);
        int iE = m1.e(j16);
        if (iF < 0 || iF > dVar.length()) {
            throw new IndexOutOfBoundsException("start (" + iF + ") offset is outside of text region " + dVar.length());
        }
        if (iE < 0 || iE > dVar.length()) {
            throw new IndexOutOfBoundsException("end (" + iE + ") offset is outside of text region " + dVar.length());
        }
        if (iF <= iE) {
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + iF + " > " + iE);
    }

    public final void a(int i16, int i17) {
        long jA = n1.a(i16, i17);
        this.f19285a.b(i16, i17, "");
        long jA2 = g.a(n1.a(this.f19286b, this.f19287c), jA);
        this.f19286b = m1.f(jA2);
        this.f19287c = m1.e(jA2);
        int i18 = this.f19288d;
        if (i18 != -1) {
            long jA3 = g.a(n1.a(i18, this.f19289e), jA);
            if (m1.b(jA3)) {
                this.f19288d = -1;
                this.f19289e = -1;
            } else {
                this.f19288d = m1.f(jA3);
                this.f19289e = m1.e(jA3);
            }
        }
    }

    public final char b(int i16) {
        int i17;
        w wVar = this.f19285a;
        i iVar = wVar.f19340b;
        if (iVar != null && i16 >= (i17 = wVar.f19341c)) {
            int i18 = iVar.f19297a;
            int i19 = iVar.f19300d;
            int i26 = iVar.f19299c;
            int i27 = i18 - (i19 - i26);
            if (i16 >= i27 + i17) {
                return wVar.f19339a.charAt(i16 - ((i27 - wVar.f19342d) + i17));
            }
            int i28 = i16 - i17;
            return i28 < i26 ? iVar.f19298b[i28] : iVar.f19298b[(i28 - i26) + i19];
        }
        return wVar.f19339a.charAt(i16);
    }

    public final int c() {
        return this.f19285a.a();
    }

    public final void d(int i16, int i17, String text) {
        kotlin.jvm.internal.o.g(text, "text");
        w wVar = this.f19285a;
        if (i16 < 0 || i16 > wVar.a()) {
            throw new IndexOutOfBoundsException("start (" + i16 + ") offset is outside of text region " + wVar.a());
        }
        if (i17 < 0 || i17 > wVar.a()) {
            throw new IndexOutOfBoundsException("end (" + i17 + ") offset is outside of text region " + wVar.a());
        }
        if (i16 > i17) {
            throw new IllegalArgumentException("Do not set reversed range: " + i16 + " > " + i17);
        }
        wVar.b(i16, i17, text);
        this.f19286b = text.length() + i16;
        this.f19287c = i16 + text.length();
        this.f19288d = -1;
        this.f19289e = -1;
    }

    public final void e(int i16, int i17) {
        w wVar = this.f19285a;
        if (i16 < 0 || i16 > wVar.a()) {
            throw new IndexOutOfBoundsException("start (" + i16 + ") offset is outside of text region " + wVar.a());
        }
        if (i17 < 0 || i17 > wVar.a()) {
            throw new IndexOutOfBoundsException("end (" + i17 + ") offset is outside of text region " + wVar.a());
        }
        if (i16 < i17) {
            this.f19288d = i16;
            this.f19289e = i17;
        } else {
            throw new IllegalArgumentException("Do not set reversed or empty range: " + i16 + " > " + i17);
        }
    }

    public final void f(int i16, int i17) {
        w wVar = this.f19285a;
        if (i16 < 0 || i16 > wVar.a()) {
            throw new IndexOutOfBoundsException("start (" + i16 + ") offset is outside of text region " + wVar.a());
        }
        if (i17 < 0 || i17 > wVar.a()) {
            throw new IndexOutOfBoundsException("end (" + i17 + ") offset is outside of text region " + wVar.a());
        }
        if (i16 <= i17) {
            this.f19286b = i16;
            this.f19287c = i17;
        } else {
            throw new IllegalArgumentException("Do not set reversed range: " + i16 + " > " + i17);
        }
    }

    public String toString() {
        return this.f19285a.toString();
    }
}

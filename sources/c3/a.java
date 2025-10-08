package c3;

/* loaded from: classes12.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final w2.d f19268a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19269b;

    public a(String text, int i16) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f19268a = new w2.d(text, null, null, 6, null);
        this.f19269b = i16;
    }

    @Override // c3.d
    public void a(f buffer) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        int i16 = buffer.f19288d;
        boolean z16 = i16 != -1;
        w2.d dVar = this.f19268a;
        if (z16) {
            buffer.d(i16, buffer.f19289e, dVar.f388478d);
        } else {
            buffer.d(buffer.f19286b, buffer.f19287c, dVar.f388478d);
        }
        int i17 = buffer.f19286b;
        int i18 = buffer.f19287c;
        if (i17 != i18) {
            i18 = -1;
        }
        int i19 = this.f19269b;
        int i26 = i18 + i19;
        int iF = ji5.p.f(i19 > 0 ? i26 - 1 : i26 - dVar.f388478d.length(), 0, buffer.c());
        buffer.f(iF, iF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f19268a.f388478d, aVar.f19268a.f388478d) && this.f19269b == aVar.f19269b;
    }

    public int hashCode() {
        return (this.f19268a.f388478d.hashCode() * 31) + this.f19269b;
    }

    public String toString() {
        return "CommitTextCommand(text='" + this.f19268a.f388478d + "', newCursorPosition=" + this.f19269b + ')';
    }
}

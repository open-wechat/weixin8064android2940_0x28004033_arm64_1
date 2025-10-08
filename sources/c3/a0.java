package c3;

/* loaded from: classes12.dex */
public final class a0 implements d {

    /* renamed from: a, reason: collision with root package name */
    public final w2.d f19270a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19271b;

    public a0(String text, int i16) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f19270a = new w2.d(text, null, null, 6, null);
        this.f19271b = i16;
    }

    @Override // c3.d
    public void a(f buffer) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        int i16 = buffer.f19288d;
        boolean z16 = i16 != -1;
        w2.d dVar = this.f19270a;
        if (z16) {
            buffer.d(i16, buffer.f19289e, dVar.f388478d);
            String str = dVar.f388478d;
            if (str.length() > 0) {
                buffer.e(i16, str.length() + i16);
            }
        } else {
            int i17 = buffer.f19286b;
            buffer.d(i17, buffer.f19287c, dVar.f388478d);
            String str2 = dVar.f388478d;
            if (str2.length() > 0) {
                buffer.e(i17, str2.length() + i17);
            }
        }
        int i18 = buffer.f19286b;
        int i19 = buffer.f19287c;
        int i26 = i18 == i19 ? i19 : -1;
        int i27 = this.f19271b;
        int i28 = i26 + i27;
        int iF = ji5.p.f(i27 > 0 ? i28 - 1 : i28 - dVar.f388478d.length(), 0, buffer.c());
        buffer.f(iF, iF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return kotlin.jvm.internal.o.b(this.f19270a.f388478d, a0Var.f19270a.f388478d) && this.f19271b == a0Var.f19271b;
    }

    public int hashCode() {
        return (this.f19270a.f388478d.hashCode() * 31) + this.f19271b;
    }

    public String toString() {
        return "SetComposingTextCommand(text='" + this.f19270a.f388478d + "', newCursorPosition=" + this.f19271b + ')';
    }
}

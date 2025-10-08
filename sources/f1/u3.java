package f1;

/* loaded from: classes12.dex */
public abstract class u3 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f225320a = wk5.i0.q("H", 10);

    public static final long a(w2.o1 style, i3.f density, b3.g fontFamilyResolver, String text, int i16) {
        kotlin.jvm.internal.o.g(style, "style");
        kotlin.jvm.internal.o.g(density, "density");
        kotlin.jvm.internal.o.g(fontFamilyResolver, "fontFamilyResolver");
        kotlin.jvm.internal.o.g(text, "text");
        ph5.p0 p0Var = ph5.p0.f327427d;
        long jB = i3.d.b(0, 0, 0, 0, 15, null);
        e3.e eVar = new e3.e(text, style, p0Var, p0Var, fontFamilyResolver, density);
        return i3.r.a(fi5.d.b((float) Math.ceil(eVar.b())), fi5.d.b((float) Math.ceil(new e3.c(eVar, i16, false, jB, null).b())));
    }
}

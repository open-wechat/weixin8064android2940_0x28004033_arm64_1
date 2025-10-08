package b43;

/* loaded from: classes8.dex */
public final class c0 implements hg.c {
    @Override // hg.c
    public String a(String libName) {
        kotlin.jvm.internal.o.g(libName, "libName");
        String strG = eo.d0.g(libName);
        kotlin.jvm.internal.o.f(strG, "find(...)");
        return strG;
    }

    @Override // hg.c
    public void loadLibrary(String libName) {
        kotlin.jvm.internal.o.g(libName, "libName");
        eo.d0.n(libName);
    }
}

package a2;

/* loaded from: classes12.dex */
public abstract class o0 {
    public static void a(p0 p0Var, p0 path, long j16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i16 & 2) != 0) {
            int i17 = z1.e.f441010e;
            j16 = z1.e.f441007b;
        }
        i iVar = (i) p0Var;
        iVar.getClass();
        kotlin.jvm.internal.o.g(path, "path");
        if (!(path instanceof i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        iVar.f721a.addPath(((i) path).f721a, z1.e.c(j16), z1.e.d(j16));
    }
}

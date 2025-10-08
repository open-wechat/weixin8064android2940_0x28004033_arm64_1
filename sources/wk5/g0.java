package wk5;

/* loaded from: classes8.dex */
public abstract class g0 extends f0 {
    public static final Float e(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        try {
            if (w.f393314a.d(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}

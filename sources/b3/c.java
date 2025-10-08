package b3;

/* loaded from: classes12.dex */
public abstract class c {
    public static final int a(r fontWeight, int i16) {
        kotlin.jvm.internal.o.g(fontWeight, "fontWeight");
        boolean z16 = fontWeight.compareTo(r.f11482g) >= 0;
        boolean z17 = i16 == 1;
        if (z17 && z16) {
            return 3;
        }
        if (z16) {
            return 1;
        }
        return z17 ? 2 : 0;
    }
}

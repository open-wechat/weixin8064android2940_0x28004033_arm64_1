package ri0;

/* loaded from: classes3.dex */
public interface m0 {
    static /* synthetic */ void a(m0 m0Var, Object obj, boolean z16, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOutputSurface");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        m0Var.b(obj, z16);
    }

    void b(Object obj, boolean z16);
}

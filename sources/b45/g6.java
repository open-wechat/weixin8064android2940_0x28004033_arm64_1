package b45;

/* loaded from: classes7.dex */
public interface g6 {
    static /* synthetic */ void a(g6 g6Var, int i16, Object obj, int i17, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCall");
        }
        if ((i17 & 2) != 0) {
            obj = null;
        }
        ((b5) g6Var).b(i16, obj);
    }
}

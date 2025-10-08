package kotlinx.coroutines;

/* loaded from: classes8.dex */
public abstract class p {
    public static /* synthetic */ boolean a(q qVar, Throwable th6, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if ((i16 & 1) != 0) {
            th6 = null;
        }
        return ((r) qVar).d(th6);
    }
}

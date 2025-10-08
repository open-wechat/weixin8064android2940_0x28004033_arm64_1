package tb4;

/* loaded from: classes10.dex */
public interface c0 {
    static /* synthetic */ void b(c0 c0Var, long j16, Object obj, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: seek");
        }
        if ((i16 & 2) != 0) {
            obj = null;
        }
        c0Var.i(j16, obj);
    }

    void i(long j16, Object obj);

    void pause();

    void resume();
}

package j11;

/* loaded from: classes8.dex */
public interface v0 {
    static /* synthetic */ void b(v0 v0Var, int i16, String str, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
        }
        if ((i17 & 2) != 0) {
            str = null;
        }
        v0Var.a(i16, str);
    }

    void a(int i16, String str);

    void onSuccess();
}

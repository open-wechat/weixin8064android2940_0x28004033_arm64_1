package nx0;

/* loaded from: classes7.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final rj.j f315045a = new mn0.i(20);

    public final g0 a(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        g0 g0Var = (g0) ((on0.f) this.f315045a).i(key);
        if (g0Var == null) {
            return null;
        }
        String str = g0Var.field_username;
        if (str == null || str.length() == 0) {
            return null;
        }
        return g0Var;
    }
}

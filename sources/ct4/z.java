package ct4;

import java.util.HashMap;
import wk5.n0;

/* loaded from: classes7.dex */
public class z extends ft4.a {

    /* renamed from: e */
    public final oh5.g f206007e = oh5.h.a(y.f206006d);

    @Override // ft4.a
    public Object clone() {
        return super.clone();
    }

    public final Object d(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        return f().get(key);
    }

    public final boolean e(String key, boolean z16) {
        kotlin.jvm.internal.o.g(key, "key");
        Object obj = f().get(key);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z16;
    }

    public final HashMap f() {
        return (HashMap) ((oh5.n) this.f206007e).getValue();
    }

    public final int g(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        Object obj = f().get(key);
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        throw new IllegalArgumentException(key);
    }

    public final long h(String key, long j16) {
        kotlin.jvm.internal.o.g(key, "key");
        Object obj = f().get(key);
        return obj instanceof Long ? ((Number) obj).longValue() : j16;
    }

    public final Object i(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        Object objD = d(key);
        if (objD != null) {
            return objD;
        }
        throw new IllegalArgumentException(key);
    }

    public final String j(String key, String defaultValue) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        Object obj = f().get(key);
        return obj instanceof String ? (String) obj : defaultValue;
    }

    public final String k(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        Object obj = f().get(key);
        if ((obj instanceof String) && (!n0.K((CharSequence) obj))) {
            return (String) obj;
        }
        throw new IllegalArgumentException(key);
    }

    public final void l(String key, Object obj) {
        kotlin.jvm.internal.o.g(key, "key");
        f().put(key, obj);
    }
}

package b43;

import android.util.Base64;

/* loaded from: classes4.dex */
public interface m extends ek.a {
    @Override // ek.a
    default void c(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        byte[] bytes = msg.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        vs4.c.b(Base64.encodeToString(bytes, 2), "appbrand_commonbinding");
    }

    @Override // ek.a
    default void f(int i16, int i17, int i18) {
        try {
            ql3.f.INSTANCE.t(i16, i17, i18);
        } catch (Exception unused) {
        }
    }

    @Override // ek.a
    default void reportKV(int i16, String value) {
        kotlin.jvm.internal.o.g(value, "value");
        try {
            ql3.f.INSTANCE.kvStat(i16, value);
        } catch (Exception unused) {
        }
    }
}

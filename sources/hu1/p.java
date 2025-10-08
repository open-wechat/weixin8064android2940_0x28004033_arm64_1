package hu1;

import android.content.Context;

/* loaded from: classes10.dex */
public interface p {
    default boolean a() {
        return false;
    }

    boolean b(s sVar);

    default Object c(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        return null;
    }

    default String d() {
        return "";
    }

    com.tencent.mm.plugin.lite.s e(s sVar);

    String f(s sVar);

    String g();

    default boolean h() {
        return false;
    }

    String i();

    boolean j();

    void k(Context context, s sVar);
}

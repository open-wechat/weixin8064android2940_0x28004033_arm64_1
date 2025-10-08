package l43;

import android.view.MotionEvent;

/* loaded from: classes3.dex */
public interface n extends l {
    p C();

    default d05.c D(Class apiClass) {
        kotlin.jvm.internal.o.g(apiClass, "apiClass");
        return C().b(apiClass);
    }

    default j f(Class apiClass) {
        kotlin.jvm.internal.o.g(apiClass, "apiClass");
        return C().a(apiClass);
    }

    default boolean m(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    void o(String str);
}

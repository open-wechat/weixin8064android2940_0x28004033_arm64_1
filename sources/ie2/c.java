package ie2;

import android.view.View;
import kotlin.coroutines.Continuation;
import qb2.fd;

/* loaded from: classes3.dex */
public interface c {
    default void a(he2.k curConfig, di5.l continueAnim) {
        kotlin.jvm.internal.o.g(curConfig, "curConfig");
        kotlin.jvm.internal.o.g(continueAnim, "continueAnim");
    }

    Integer b();

    View c(View view, fd fdVar, he2.o0 o0Var);

    default Object d(View view, fd fdVar, Continuation continuation) {
        return oh5.f0.f319900a;
    }

    int getLayoutId();
}

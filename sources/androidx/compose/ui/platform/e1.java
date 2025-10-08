package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* loaded from: classes8.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final e1 f6232d = new e1();

    public e1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Choreographer choreographer;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            choreographer = Choreographer.getInstance();
        } else {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            choreographer = (Choreographer) kotlinx.coroutines.l.e(kotlinx.coroutines.internal.b0.f293133a, new d1(null));
        }
        kotlin.jvm.internal.o.f(choreographer, "if (isMainThread()) Chor\u2026eographer.getInstance() }");
        Handler handlerA = c4.k.a(Looper.getMainLooper());
        kotlin.jvm.internal.o.f(handlerA, "createAsync(Looper.getMainLooper())");
        i1 i1Var = new i1(choreographer, handlerA, null);
        return i1Var.plus(i1Var.f6273q);
    }
}

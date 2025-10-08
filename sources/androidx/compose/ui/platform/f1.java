package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* loaded from: classes8.dex */
public final class f1 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        Choreographer choreographer = Choreographer.getInstance();
        kotlin.jvm.internal.o.f(choreographer, "getInstance()");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException("no Looper on this thread".toString());
        }
        Handler handlerA = c4.k.a(looperMyLooper);
        kotlin.jvm.internal.o.f(handlerA, "createAsync(\n           \u2026d\")\n                    )");
        i1 i1Var = new i1(choreographer, handlerA, null);
        return i1Var.plus(i1Var.f6273q);
    }
}

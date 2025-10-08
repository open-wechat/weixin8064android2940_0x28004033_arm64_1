package oz2;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes6.dex */
public final class p4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f323404d;

    public p4(n4 n4Var) {
        this.f323404d = n4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var = this.f323404d;
        n4Var.a();
        Object systemService = n4Var.a().getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(n4Var.a(), 0);
        n4Var.a().setCursorVisible(false);
        n4Var.a().setCursorVisible(true);
    }
}

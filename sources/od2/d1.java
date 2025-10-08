package od2;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes3.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f318068d;

    public d1(u0 u0Var) {
        this.f318068d = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u0 u0Var = this.f318068d;
        u0Var.f318597h.requestFocus();
        Object systemService = u0Var.f318597h.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(u0Var.f318597h, 0);
    }
}

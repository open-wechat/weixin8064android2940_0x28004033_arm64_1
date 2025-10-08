package cl3;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes7.dex */
public final class m4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p4 f24892d;

    public m4(p4 p4Var) {
        this.f24892d = p4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p4 p4Var = this.f24892d;
        Object systemService = p4Var.f24922f.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(p4Var.f24926m, 0);
    }
}

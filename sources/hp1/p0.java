package hp1;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes6.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f264039d;

    public p0(q0 q0Var) {
        this.f264039d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f264039d;
        q0Var.f264054a.hideVKB();
        ((InputMethodManager) q0Var.f264054a.getSystemService("input_method")).hideSoftInputFromWindow(q0Var.f264054a.K1.getWindowToken(), 0);
    }
}

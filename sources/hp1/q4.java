package hp1;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes6.dex */
public class q4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r4 f264057d;

    public q4(r4 r4Var) {
        this.f264057d = r4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r4 r4Var = this.f264057d;
        r4Var.f264072c.hideVKB();
        ((InputMethodManager) r4Var.f264072c.getSystemService("input_method")).hideSoftInputFromWindow(r4Var.f264072c.K.getWindowToken(), 0);
    }
}

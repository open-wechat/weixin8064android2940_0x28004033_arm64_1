package um;

import android.widget.EditText;

/* loaded from: classes.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f374223d;

    public v(a0 a0Var) {
        this.f374223d = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f374223d;
        a0.K3(a0Var).b().getInputText();
        a0Var.C3();
        EditText inputText = a0.K3(a0Var).b().getInputText();
        if (inputText != null) {
            inputText.requestFocus();
            inputText.postDelayed(new u(a0Var), 128L);
        }
    }
}

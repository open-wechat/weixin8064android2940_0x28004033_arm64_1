package od2;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes4.dex */
public final class w3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f318656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f318657e;

    public w3(s3 s3Var, EditText editText) {
        this.f318656d = s3Var;
        this.f318657e = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s3 s3Var = this.f318656d;
        s3Var.f318531d.requestFocus();
        Object systemService = this.f318657e.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(s3Var.f318531d, 2);
    }
}

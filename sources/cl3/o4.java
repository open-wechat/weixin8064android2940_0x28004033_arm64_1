package cl3;

import android.content.DialogInterface;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes7.dex */
public final class o4 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ p4 f24912d;

    public o4(p4 p4Var) {
        this.f24912d = p4Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        p4 p4Var = this.f24912d;
        Object systemService = p4Var.f24922f.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        EditText editText = p4Var.f24926m;
        inputMethodManager.hideSoftInputFromWindow(editText != null ? editText.getWindowToken() : null, 0);
    }
}

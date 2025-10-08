package sz2;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import tw4.f3;

/* loaded from: classes.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f359976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f359977e;

    public t0(f3 f3Var, v0 v0Var) {
        this.f359976d = f3Var;
        this.f359977e = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f3 f3Var = this.f359976d;
        f3Var.M.performClick();
        f3Var.M.requestFocus();
        EditText editText = f3Var.M;
        editText.setSelection(editText.getText().length());
        Object systemService = this.f359977e.getActivity().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(f3Var.M, 0);
        }
    }
}

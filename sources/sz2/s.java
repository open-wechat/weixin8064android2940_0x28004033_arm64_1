package sz2;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import tw4.f3;

/* loaded from: classes.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f359966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f359967e;

    public s(f3 f3Var, t tVar) {
        this.f359966d = f3Var;
        this.f359967e = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f3 f3Var = this.f359966d;
        f3Var.M.performClick();
        f3Var.M.requestFocus();
        EditText editText = f3Var.M;
        editText.setSelection(editText.getText().length());
        Object systemService = this.f359967e.getActivity().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(f3Var.M, 0);
        }
    }
}

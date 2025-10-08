package lb1;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes7.dex */
public final class d3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k3 f297109d;

    public d3(k3 k3Var) {
        this.f297109d = k3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText = this.f297109d.f297207g;
        if (editText != null) {
            kotlin.jvm.internal.o.d(editText);
            Object systemService = editText.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                editText.requestFocus();
                inputMethodManager.showSoftInput(editText, 0);
            }
        }
    }
}

package pa2;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f326141d;

    public i(j jVar) {
        this.f326141d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f326141d;
        EditText editText = jVar.f326146e;
        if (editText != null) {
            editText.requestFocus();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) jVar.f326142a.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(jVar.f326146e, 0);
        }
    }
}

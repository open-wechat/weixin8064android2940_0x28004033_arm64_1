package xf4;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f423023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f423024e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f423025f;

    public c(boolean z16, EditText editText, Context context) {
        this.f423023d = z16;
        this.f423024e = editText;
        this.f423025f = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditText editText;
        if (this.f423023d && (editText = this.f423024e) != null && eo.h.c(28)) {
            editText.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) this.f423025f.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 0);
            }
        }
    }
}

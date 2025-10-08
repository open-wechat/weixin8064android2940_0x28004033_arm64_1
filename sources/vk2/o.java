package vk2;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f383851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f383852e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f383853f;

    public o(EditText editText, String str, r rVar) {
        this.f383851d = editText;
        this.f383852e = str;
        this.f383853f = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        EditText editText = this.f383851d;
        try {
            editText.setSelection(this.f383852e.length());
            this.f383853f.getClass();
            if (editText != null) {
                editText.requestFocus();
            }
            InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 0);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "FinderLiveShoppingEditAdapter");
        }
    }
}

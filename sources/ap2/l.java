package ap2;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import wk5.n0;

/* loaded from: classes6.dex */
public final class l implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ w f8540d;

    /* renamed from: e */
    public final /* synthetic */ int f8541e;

    /* renamed from: f */
    public final /* synthetic */ EditText f8542f;

    public l(w wVar, int i16, EditText editText) {
        this.f8540d = wVar;
        this.f8541e = i16;
        this.f8542f = editText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (6 != i16) {
            return false;
        }
        r rVar = (r) this.f8540d.f8566e.get(this.f8541e);
        EditText editText = this.f8542f;
        String string = n0.q0(editText.getText().toString()).toString();
        rVar.getClass();
        kotlin.jvm.internal.o.g(string, "<set-?>");
        rVar.f8556a = string;
        editText.clearFocus();
        Object systemService = editText.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        return true;
    }
}

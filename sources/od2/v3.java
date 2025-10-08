package od2;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;

/* loaded from: classes4.dex */
public final class v3 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f318635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f318636e;

    public v3(s3 s3Var, EditText editText) {
        this.f318635d = s3Var;
        this.f318636e = editText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (6 != i16) {
            return false;
        }
        s3 s3Var = this.f318635d;
        s3Var.f318531d.clearFocus();
        Object systemService = this.f318636e.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(s3Var.f318531d.getWindowToken(), 0);
        return true;
    }
}

package od2;

import android.content.Context;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import qb2.ee;

/* loaded from: classes3.dex */
public final class x0 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f318674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318675e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditText f318676f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u0 f318677g;

    public x0(g1 g1Var, int i16, EditText editText, u0 u0Var) {
        this.f318674d = g1Var;
        this.f318675e = i16;
        this.f318676f = editText;
        this.f318677g = u0Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (6 != i16) {
            return false;
        }
        g1 g1Var = this.f318674d;
        ee eeVar = (ee) g1Var.f318174i.get(this.f318675e);
        EditText editText = this.f318676f;
        String string = wk5.n0.q0(editText.getText().toString()).toString();
        eeVar.getClass();
        kotlin.jvm.internal.o.g(string, "<set-?>");
        eeVar.f334311a = string;
        Context context = editText.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!g1Var.v(context)) {
            return true;
        }
        u0 u0Var = this.f318677g;
        u0Var.f318597h.clearFocus();
        Object systemService = editText.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(u0Var.f318597h.getWindowToken(), 0);
        g1Var.f318182t = false;
        return true;
    }
}

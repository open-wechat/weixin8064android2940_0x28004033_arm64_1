package ke2;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.widget.bv;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class w implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f288927d;

    public w(x xVar) {
        this.f288927d = xVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 == 3) {
            x xVar = this.f288927d;
            EditText editText = xVar.f288933i;
            InputMethodManager inputMethodManager = (InputMethodManager) xVar.c().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(editText != null ? editText.getWindowToken() : null, 0);
            }
            bv bvVar = xVar.f288939r;
            if (bvVar != null) {
                bvVar.b();
            }
            bv bvVar2 = xVar.f288940s;
            if (bvVar2 != null) {
                bvVar2.e();
            }
            x0 x0Var = xVar.f288929e;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, p1.f293216c, null, new v(xVar, textView, null), 2, null);
            }
        }
        return false;
    }
}

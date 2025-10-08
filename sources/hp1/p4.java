package hp1;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.widget.edittext.PasterEditText;

/* loaded from: classes6.dex */
public class p4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PasterEditText f264048d;

    /* renamed from: e */
    public final /* synthetic */ r4 f264049e;

    public p4(r4 r4Var, PasterEditText pasterEditText) {
        this.f264049e = r4Var;
        this.f264048d = pasterEditText;
    }

    @Override // java.lang.Runnable
    public void run() {
        PasterEditText pasterEditText = this.f264048d;
        pasterEditText.requestFocus();
        ((InputMethodManager) this.f264049e.f264072c.getContext().getSystemService("input_method")).showSoftInput(pasterEditText, 0);
    }
}

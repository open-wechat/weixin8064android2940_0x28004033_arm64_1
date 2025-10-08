package hp1;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.widget.edittext.PasterEditText;

/* loaded from: classes6.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PasterEditText f264026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f264027e;

    public o0(q0 q0Var, PasterEditText pasterEditText) {
        this.f264027e = q0Var;
        this.f264026d = pasterEditText;
    }

    @Override // java.lang.Runnable
    public void run() {
        PasterEditText pasterEditText = this.f264026d;
        pasterEditText.requestFocus();
        ((InputMethodManager) this.f264027e.f264054a.getContext().getSystemService("input_method")).showSoftInput(pasterEditText, 0);
    }
}

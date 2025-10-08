package oe1;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.appbrand.widget.sms.EditVerifyCodeViewNew;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EditVerifyCodeViewNew f318881d;

    public g(EditVerifyCodeViewNew editVerifyCodeViewNew) {
        this.f318881d = editVerifyCodeViewNew;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditVerifyCodeViewNew editVerifyCodeViewNew = this.f318881d;
        InputMethodManager inputMethodManager = (InputMethodManager) editVerifyCodeViewNew.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            editVerifyCodeViewNew.f86842f.requestFocus();
            inputMethodManager.showSoftInput(editVerifyCodeViewNew.f86842f, 0);
        }
    }
}

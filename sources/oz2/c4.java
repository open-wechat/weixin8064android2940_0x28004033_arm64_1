package oz2;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;

/* loaded from: classes.dex */
public class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelUI f323287d;

    public c4(ContactLabelUI contactLabelUI) {
        this.f323287d = contactLabelUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ContactLabelUI contactLabelUI = this.f323287d;
        contactLabelUI.f134810f.M.performClick();
        contactLabelUI.f134810f.M.requestFocus();
        EditText editText = contactLabelUI.f134810f.M;
        editText.setSelection(editText.getText().length());
        ((InputMethodManager) contactLabelUI.getContext().getSystemService("input_method")).showSoftInput(contactLabelUI.f134810f.M, 0);
    }
}

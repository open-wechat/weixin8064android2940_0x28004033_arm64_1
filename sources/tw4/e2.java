package tw4;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.tencent.mm.ui.base.MMFormMobileInputView;

/* loaded from: classes6.dex */
public class e2 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MMFormMobileInputView f367612d;

    public e2(MMFormMobileInputView mMFormMobileInputView) {
        this.f367612d = mMFormMobileInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        MMFormMobileInputView mMFormMobileInputView = this.f367612d;
        String string = mMFormMobileInputView.f185762e.getText().toString();
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            mMFormMobileInputView.f185762e.setText("+");
            EditText editText = mMFormMobileInputView.f185762e;
            editText.setSelection(editText.getText().toString().length());
        } else if (!string.contains("+")) {
            mMFormMobileInputView.f185762e.setText("+".concat(string));
            EditText editText2 = mMFormMobileInputView.f185762e;
            editText2.setSelection(editText2.getText().toString().length());
        } else if (string.length() > 1) {
            String strSubstring = string.substring(1);
            if (strSubstring.length() > 4) {
                mMFormMobileInputView.f185762e.setText(strSubstring.substring(0, 4));
                return;
            }
        }
        mMFormMobileInputView.getClass();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

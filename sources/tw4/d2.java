package tw4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.base.MMFormMobileInputView;

/* loaded from: classes6.dex */
public class d2 implements TextWatcher {

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.g5 f367597d = new com.tencent.mm.sdk.platformtools.g5();

    /* renamed from: e */
    public final /* synthetic */ MMFormMobileInputView f367598e;

    public d2(MMFormMobileInputView mMFormMobileInputView) {
        this.f367598e = mMFormMobileInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        MMFormMobileInputView mMFormMobileInputView = this.f367598e;
        int selectionEnd = mMFormMobileInputView.f185763f.getSelectionEnd();
        String string = mMFormMobileInputView.f185763f.getText().toString();
        String strSubstring = mMFormMobileInputView.f185763f.getText().toString().substring(0, selectionEnd);
        if (string == null || string.equals(mMFormMobileInputView.f185766i)) {
            return;
        }
        String string2 = mMFormMobileInputView.f185762e.getText().toString();
        String strReplace = string2.replace("+", "");
        com.tencent.mm.sdk.platformtools.g5 g5Var = this.f367597d;
        mMFormMobileInputView.f185766i = g5Var.f(strReplace, string);
        mMFormMobileInputView.f185767m = g5Var.f(string2.replace("+", ""), strSubstring);
        if (string.equals(mMFormMobileInputView.f185766i)) {
            return;
        }
        mMFormMobileInputView.f185763f.setText(mMFormMobileInputView.f185766i);
        int length = mMFormMobileInputView.f185763f.getText().toString().length();
        try {
            if (strSubstring != null) {
                mMFormMobileInputView.f185767m = g5Var.f(string2.replace("+", ""), strSubstring);
                if (string.length() > 13 && selectionEnd <= length) {
                    mMFormMobileInputView.f185763f.setSelection(strSubstring.length());
                } else if (selectionEnd > length || mMFormMobileInputView.f185767m.toString().length() > length) {
                    mMFormMobileInputView.f185763f.setSelection(length - Math.abs(string.length() - selectionEnd));
                } else {
                    mMFormMobileInputView.f185763f.setSelection(mMFormMobileInputView.f185767m.toString().length());
                }
            } else {
                mMFormMobileInputView.f185763f.setSelection(0);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMFormMobileInputView", e16, "", new Object[0]);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

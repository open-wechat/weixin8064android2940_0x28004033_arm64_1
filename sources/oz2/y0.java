package oz2;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelCreateUI;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.vj;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class y0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelCreateUI f323483d;

    public y0(ContactLabelCreateUI contactLabelCreateUI) {
        this.f323483d = contactLabelCreateUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws JSONException {
        Editable text;
        ContactLabelCreateUI contactLabelCreateUI = this.f323483d;
        if (contactLabelCreateUI.f134742n) {
            return;
        }
        if (editable != null) {
            String string = editable.toString();
            int iF = q3.f(string);
            int i16 = contactLabelCreateUI.f134743o;
            if (iF > i16) {
                int iC = q3.c(i16, string);
                int i17 = contactLabelCreateUI.f134743o;
                if ((1 <= iC && iC < i17) && iC < string.length()) {
                    contactLabelCreateUI.f134742n = true;
                    MMClearEditText mMClearEditText = contactLabelCreateUI.f134737f;
                    if (mMClearEditText != null) {
                        String strSubstring = string.substring(0, iC + 1);
                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        mMClearEditText.setText(strSubstring);
                    }
                    MMClearEditText mMClearEditText2 = contactLabelCreateUI.f134737f;
                    if (mMClearEditText2 != null) {
                        if (mMClearEditText2 != null && (text = mMClearEditText2.getText()) != null) {
                            iC = text.length();
                        }
                        mMClearEditText2.setSelection(iC);
                    }
                    contactLabelCreateUI.f134742n = false;
                }
                TextView textView = contactLabelCreateUI.f134738g;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = contactLabelCreateUI.f134738g;
                if (textView2 != null) {
                    textView2.setText(contactLabelCreateUI.getString(R.string.g9t, Integer.valueOf(i17 / 2)));
                }
                vj.f197778a.a();
            } else {
                TextView textView3 = contactLabelCreateUI.f134738g;
                if (textView3 != null) {
                    textView3.setVisibility(4);
                }
            }
        }
        contactLabelCreateUI.N6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

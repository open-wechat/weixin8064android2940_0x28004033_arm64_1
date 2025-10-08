package oe1;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.widget.sms.EditVerifyCodeView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ EditVerifyCodeView f318877d;

    public a(EditVerifyCodeView editVerifyCodeView) {
        this.f318877d = editVerifyCodeView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable == null || editable.length() == 0) {
            return;
        }
        m2.j("MicroMsg.EditVerifyCodeView", "afterTextChanged:%s", editable.toString());
        EditVerifyCodeView editVerifyCodeView = this.f318877d;
        if (editVerifyCodeView.f86834e.length() < 6) {
            editVerifyCodeView.f86834e.append(editable.toString());
            StringBuilder sb6 = editVerifyCodeView.f86834e;
            String string = sb6.toString();
            m2.j("MicroMsg.EditVerifyCodeView", "mBuilder:" + ((Object) sb6), null);
            int length = string.length();
            if (length > 0 && length <= 6) {
                int i16 = length - 1;
                TextView[] textViewArr = editVerifyCodeView.f86836g;
                textViewArr[i16].setVisibility(0);
                textViewArr[i16].setText(String.valueOf(string.charAt(i16)));
                editVerifyCodeView.f86835f[i16].setVisibility(4);
            }
        }
        editable.delete(0, editable.length());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

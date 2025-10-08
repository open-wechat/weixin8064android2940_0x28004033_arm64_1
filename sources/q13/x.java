package q13;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;

/* loaded from: classes7.dex */
public class x implements TextWatcher {
    public x(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI) {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        if (iIndexOf >= 0 && length - iIndexOf > 3) {
            editable.delete(iIndexOf + 3, length);
            return;
        }
        if (iIndexOf > 6) {
            editable.delete(6, iIndexOf);
        } else {
            if (iIndexOf != -1 || length <= 6) {
                return;
            }
            editable.delete(6, length);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

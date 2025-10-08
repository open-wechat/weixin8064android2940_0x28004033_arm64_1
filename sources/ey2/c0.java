package ey2;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayGiveCardUI;

/* loaded from: classes10.dex */
public class c0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayGiveCardUI f224523d;

    public c0(HoneyPayGiveCardUI honeyPayGiveCardUI) {
        this.f224523d = honeyPayGiveCardUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        if (iIndexOf >= 0 && length - iIndexOf > 2) {
            editable.delete(iIndexOf + 3, length);
        }
        HoneyPayGiveCardUI.M6(this.f224523d);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

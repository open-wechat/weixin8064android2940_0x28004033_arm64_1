package com.tencent.mm.plugin.recharge.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class a implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MallEditText f145925d;

    public a(MallEditText mallEditText) {
        this.f145925d = mallEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        String string = charSequence.toString();
        MallEditText mallEditText = this.f145925d;
        int selectionStart = mallEditText.f145870g.getSelectionStart();
        String string2 = "";
        if (string != null) {
            StringBuilder sb6 = new StringBuilder(string.replaceAll(" ", ""));
            int length = sb6.length();
            if (length >= 4) {
                sb6.insert(3, ' ');
            }
            if (length >= 8) {
                sb6.insert(8, ' ');
            }
            string2 = sb6.toString();
            int length2 = string2.length();
            int i19 = mallEditText.f145883w;
            if (length2 > i19) {
                if ((selectionStart == 4 || selectionStart == 9) && i18 == 1) {
                    selectionStart++;
                } else if ((selectionStart == 4 || selectionStart == 9) && i18 > 1) {
                    selectionStart += i18;
                }
            } else if (length2 < i19 && (selectionStart == 4 || selectionStart == 9)) {
                selectionStart--;
            }
            mallEditText.f145883w = length2;
        }
        if (string.equals(string2)) {
            mallEditText.b();
            return;
        }
        mallEditText.f145870g.setText(string2);
        int i26 = mallEditText.f145883w;
        if (selectionStart < i26) {
            mallEditText.f145870g.setSelection(selectionStart);
        } else {
            mallEditText.f145870g.setSelection(i26);
        }
    }
}

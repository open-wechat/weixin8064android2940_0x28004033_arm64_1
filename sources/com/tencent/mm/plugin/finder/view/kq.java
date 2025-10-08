package com.tencent.mm.plugin.finder.view;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class kq implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public int f124522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SignatureEditText f124523e;

    public kq(SignatureEditText signatureEditText) {
        this.f124523e = signatureEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f124522d = charSequence != null ? charSequence.length() : 0;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        String str;
        SignatureEditText signatureEditText = this.f124523e;
        if (signatureEditText.getAllowEmptyLine()) {
            return;
        }
        if ((charSequence != null ? charSequence.length() : 0) < this.f124522d) {
            int selectionEnd = signatureEditText.getSelectionEnd() - 1 > 0 ? signatureEditText.getSelectionEnd() : 0;
            Editable originText = signatureEditText.getOriginText();
            if (selectionEnd < originText.length()) {
                Iterator it = wk5.n0.N(originText).iterator();
                int length = 0;
                while (true) {
                    if (!it.hasNext()) {
                        str = "";
                        break;
                    }
                    str = (String) it.next();
                    if (length <= selectionEnd && selectionEnd <= str.length() + length) {
                        break;
                    } else {
                        length += str.length() + 1;
                    }
                }
                if (length >= originText.length()) {
                    return;
                }
                int length2 = str.length() + length;
                int length3 = originText.length() - 1;
                if (length2 > length3) {
                    length2 = length3;
                }
                if (wk5.n0.q0(str).toString().length() == 0) {
                    signatureEditText.setText(wk5.n0.U(signatureEditText.getOriginText(), length, length2 + 1));
                    int i19 = length - 1;
                    signatureEditText.setSelection(i19 > 0 ? i19 : 0);
                }
            }
        }
    }
}

package com.tencent.mm.plugin.finder.view;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class lq implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SignatureEditText f124591d;

    public lq(SignatureEditText signatureEditText) {
        this.f124591d = signatureEditText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (!(keyEvent != null && keyEvent.getKeyCode() == 66)) {
            return false;
        }
        SignatureEditText signatureEditText = this.f124591d;
        if (signatureEditText.getAllowEmptyLine()) {
            return false;
        }
        int selectionEnd = signatureEditText.getSelectionEnd();
        if (selectionEnd >= signatureEditText.getOriginText().length()) {
            return selectionEnd == signatureEditText.getOriginText().length() && wk5.n0.q0((String) ph5.n0.g0(wk5.n0.N(signatureEditText.getOriginText()))).toString().length() == 0;
        }
        if (selectionEnd <= 0) {
            return true;
        }
        return !(signatureEditText.getText().charAt(selectionEnd - 1) != '\n' && signatureEditText.getText().charAt(selectionEnd) != '\n');
    }
}

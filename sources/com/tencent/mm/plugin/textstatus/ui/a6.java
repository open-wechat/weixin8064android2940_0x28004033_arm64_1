package com.tencent.mm.plugin.textstatus.ui;

import android.text.Editable;
import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class a6 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163772d;

    public a6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f163772d = textStatusDoWhatActivityV2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        String string;
        Editable text;
        String string2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "initCustomStatusView: actionId:%s", Integer.valueOf(i16));
        if (i16 == 6) {
            TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f163772d;
            MMEditText mMEditText = textStatusDoWhatActivityV2.D;
            if (mMEditText == null || (text = mMEditText.getText()) == null || (string2 = text.toString()) == null || (string = wk5.n0.q0(string2).toString()) == null) {
                string = "";
            }
            if (string.length() > 0) {
                textStatusDoWhatActivityV2.getClass();
                textStatusDoWhatActivityV2.f163603m = string;
                TextStatusDoWhatActivityV2 textStatusDoWhatActivityV22 = this.f163772d;
                TextStatusDoWhatActivityV2.O6(textStatusDoWhatActivityV22, textStatusDoWhatActivityV22.P, false, false, 6, null);
            }
        }
        return false;
    }
}

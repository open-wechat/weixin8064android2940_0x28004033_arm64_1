package com.tencent.mm.plugin.finder.activity.uic;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class u0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96463d;

    public u0(c1 c1Var) {
        this.f96463d = c1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length;
        c1 c1Var = this.f96463d;
        if (editable != null) {
            length = editable.toString().length();
            if (8 <= length && length < 10) {
                TextView textView = c1Var.f96367u;
                if (textView != null) {
                    textView.setTextColor(c1Var.getResources().getColor(R.color.FG_1));
                }
                TextView textView2 = c1Var.f96367u;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(10 - length));
                }
            } else if (length == 10) {
                TextView textView3 = c1Var.f96367u;
                if (textView3 != null) {
                    textView3.setTextColor(c1Var.getResources().getColor(R.color.FG_1));
                }
                TextView textView4 = c1Var.f96367u;
                if (textView4 != null) {
                    textView4.setText("");
                }
            } else if (length > 10) {
                TextView textView5 = c1Var.f96367u;
                if (textView5 != null) {
                    textView5.setTextColor(c1Var.getResources().getColor(R.color.f35373ac));
                }
                TextView textView6 = c1Var.f96367u;
                if (textView6 != null) {
                    textView6.setText(String.valueOf(10 - length));
                }
            } else {
                TextView textView7 = c1Var.f96367u;
                if (textView7 != null) {
                    textView7.setText("");
                }
            }
        } else {
            length = 0;
        }
        c1Var.I3(false, 0);
        MMEditText mMEditText = c1Var.f96355f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        Editable text = mMEditText.getText();
        c1.D3(c1Var, length, text != null ? text.length() : 0);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

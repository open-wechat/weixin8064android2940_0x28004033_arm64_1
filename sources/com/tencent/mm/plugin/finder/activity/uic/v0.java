package com.tencent.mm.plugin.finder.activity.uic;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class v0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96470d;

    public v0(c1 c1Var) {
        this.f96470d = c1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        int length = (editable == null || (string = editable.toString()) == null) ? 0 : string.length();
        i0 i0Var = c1.N;
        boolean z16 = length < i0.a(i0Var) && i0.a(i0Var) + (-10) <= length;
        c1 c1Var = this.f96470d;
        if (z16) {
            TextView textView = c1Var.f96368v;
            if (textView != null) {
                textView.setTextColor(c1Var.getResources().getColor(R.color.FG_1));
            }
            TextView textView2 = c1Var.f96368v;
            if (textView2 != null) {
                textView2.setText(String.valueOf(i0.a(i0Var) - length));
            }
            c1.B3(c1Var, true);
        } else if (length == i0.a(i0Var)) {
            TextView textView3 = c1Var.f96368v;
            if (textView3 != null) {
                textView3.setTextColor(c1Var.getResources().getColor(R.color.FG_1));
            }
            TextView textView4 = c1Var.f96368v;
            if (textView4 != null) {
                textView4.setText("");
            }
            c1.B3(c1Var, false);
        } else if (length > i0.a(i0Var)) {
            TextView textView5 = c1Var.f96368v;
            if (textView5 != null) {
                textView5.setTextColor(c1Var.getResources().getColor(R.color.f35373ac));
            }
            TextView textView6 = c1Var.f96368v;
            if (textView6 != null) {
                textView6.setText(String.valueOf(i0.a(i0Var) - length));
            }
            c1.B3(c1Var, true);
        } else {
            TextView textView7 = c1Var.f96368v;
            if (textView7 != null) {
                textView7.setText("");
            }
            c1.B3(c1Var, false);
        }
        MMEditText mMEditText = c1Var.f96354e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        Editable text = mMEditText.getText();
        c1.D3(c1Var, text != null ? text.length() : 0, length);
        c1Var.I3(false, 0);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

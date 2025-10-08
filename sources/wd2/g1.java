package wd2;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class g1 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390879d;

    public g1(x3 x3Var) {
        this.f390879d = x3Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        x3 x3Var = this.f390879d;
        x3Var.f391157j2 = true;
        x3Var.C3();
        String string = x3Var.P3().getText().toString();
        if (wk5.n0.A(string, "\n\n", false, 2, null)) {
            int selectionEnd = x3Var.P3().getSelectionEnd();
            x3Var.P3().setText(wk5.i0.r(string, "\n\n", "\n", false));
            MMEditText mMEditTextP3 = x3Var.P3();
            int i16 = selectionEnd - 1;
            if (i16 < 0) {
                i16 = 0;
            }
            mMEditTextP3.setSelection(i16);
        } else if (wk5.i0.w(string, "\n", false)) {
            int selectionEnd2 = x3Var.P3().getSelectionEnd();
            x3Var.P3().setText(wk5.n0.T(string, "\n"));
            MMEditText mMEditTextP32 = x3Var.P3();
            int i17 = selectionEnd2 - 1;
            if (i17 < 0) {
                i17 = 0;
            }
            mMEditTextP32.setSelection(i17);
        }
        MMEditText mMEditTextP33 = x3Var.P3();
        kotlin.jvm.internal.o.f(mMEditTextP33, "access$getMEditView(...)");
        TextView textView = (TextView) ((oh5.n) x3Var.E).getValue();
        kotlin.jvm.internal.o.f(textView, "access$getMLimitText(...)");
        a45.f fVarB = a45.f.b(mMEditTextP33);
        fVarB.f1004f = 0;
        int i18 = x3Var.L1;
        fVarB.f1003e = i18;
        fVarB.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        fVarB.f999a = true;
        fVarB.d(new y(textView, i18, 10));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

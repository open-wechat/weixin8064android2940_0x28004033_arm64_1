package wd2;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class h1 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390891d;

    public h1(x3 x3Var) {
        this.f390891d = x3Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        x3 x3Var = this.f390891d;
        x3Var.f391157j2 = true;
        x3Var.C3();
        MMEditText mMEditTextQ3 = x3Var.Q3();
        kotlin.jvm.internal.o.f(mMEditTextQ3, "access$getMNewTitleEditText(...)");
        TextView textView = (TextView) ((oh5.n) x3Var.f391165q).getValue();
        kotlin.jvm.internal.o.f(textView, "access$getMNewTitleLimitText(...)");
        a45.f fVarB = a45.f.b(mMEditTextQ3);
        fVarB.f1004f = 0;
        int i16 = x3Var.K1;
        fVarB.f1003e = i16;
        fVarB.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        fVarB.f999a = true;
        fVarB.d(new y(textView, i16, 5));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

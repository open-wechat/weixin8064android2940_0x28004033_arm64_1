package k55;

import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public final class d0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286442d;

    public d0(k0 k0Var) {
        this.f286442d = k0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        k0 k0Var = this.f286442d;
        CharSequence text = k0Var.f286472h.getText();
        k0Var.f286473i = text instanceof Spannable ? (Spannable) text : null;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
        k0 k0Var = this.f286442d;
        if (!k0Var.f286488x) {
            k0Var.l();
            k0Var.k();
        }
        k0Var.d();
        k0Var.f286472h.setCursorVisible(true);
        k0Var.P = k0Var.f286472h.getSelectionStart();
    }
}

package vi2;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes2.dex */
public final class e0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f382220d;

    public e0(u0 u0Var) {
        this.f382220d = u0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            this.f382220d.Q3().a(editable.toString(), editable);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

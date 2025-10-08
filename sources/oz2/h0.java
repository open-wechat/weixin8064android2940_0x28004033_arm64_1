package oz2;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;

/* loaded from: classes7.dex */
public final class h0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f323322d;

    public h0(ContactEditLabel contactEditLabel) {
        this.f323322d = new com.tencent.mm.sdk.platformtools.e4(new g0(contactEditLabel), false);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f323322d;
        e4Var.d();
        e4Var.c(500L, 500L);
    }
}

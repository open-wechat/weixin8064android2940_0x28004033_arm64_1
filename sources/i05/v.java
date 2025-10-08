package i05;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.ui.contact.privacy.ContactMgrUIBase;

/* loaded from: classes7.dex */
public class v implements TextWatcher {

    /* renamed from: d */
    public final e4 f266061d = new e4(new u(this), false);

    /* renamed from: e */
    public final /* synthetic */ ContactMgrUIBase f266062e;

    public v(ContactMgrUIBase contactMgrUIBase) {
        this.f266062e = contactMgrUIBase;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        e4 e4Var = this.f266061d;
        e4Var.d();
        e4Var.c(500L, 500L);
    }
}

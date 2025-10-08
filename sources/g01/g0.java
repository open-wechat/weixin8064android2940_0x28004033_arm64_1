package g01;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountVerifyUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class g0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountVerifyUI f234531d;

    public g0(SecurityAccountVerifyUI securityAccountVerifyUI) {
        this.f234531d = securityAccountVerifyUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f234531d.enableOptionMenu((editable == null || x8.K0(editable.toString())) ? false : true);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

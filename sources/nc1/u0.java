package nc1;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardVerifyPwdFrag;

/* loaded from: classes8.dex */
public class u0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ AppBrandIDCardVerifyPwdFrag f309874d;

    public u0(AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag) {
        this.f309874d = appBrandIDCardVerifyPwdFrag;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag = this.f309874d;
        if (appBrandIDCardVerifyPwdFrag.f84334q.getText().toString().length() > 0) {
            appBrandIDCardVerifyPwdFrag.f84333p.setEnabled(true);
        } else {
            appBrandIDCardVerifyPwdFrag.f84333p.setEnabled(false);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

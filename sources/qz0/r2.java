package qz0;

import android.text.InputFilter;
import android.text.Spanned;
import com.tencent.mm.plugin.account.bind.ui.BindMobileVerifyUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class r2 implements InputFilter {
    public r2(BindMobileVerifyUI bindMobileVerifyUI) {
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        return x8.r(charSequence);
    }
}

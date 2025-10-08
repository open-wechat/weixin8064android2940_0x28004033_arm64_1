package ey2;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayModifyQuotaUI;

/* loaded from: classes10.dex */
public class z0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HoneyPayModifyQuotaUI f224606d;

    public z0(HoneyPayModifyQuotaUI honeyPayModifyQuotaUI) {
        this.f224606d = honeyPayModifyQuotaUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        if (iIndexOf >= 0 && length - iIndexOf > 2) {
            editable.delete(iIndexOf + 3, length);
        }
        HoneyPayModifyQuotaUI.M6(this.f224606d);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

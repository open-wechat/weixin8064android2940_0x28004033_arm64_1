package hp1;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class d0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ CollectCreateQRCodeNewUI f263889d;

    public d0(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI) {
        this.f263889d = collectCreateQRCodeNewUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        double dF = x8.F(editable.toString(), 0.0d);
        CollectCreateQRCodeNewUI collectCreateQRCodeNewUI = this.f263889d;
        if (!collectCreateQRCodeNewUI.f90960e.n() || dF < 0.01d) {
            collectCreateQRCodeNewUI.f90964i.e(false);
        } else {
            collectCreateQRCodeNewUI.f90964i.e(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

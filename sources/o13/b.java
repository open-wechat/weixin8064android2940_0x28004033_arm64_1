package o13;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyMoneyInputView;
import com.tencent.mm.plugin.luckymoney.ui.nj;

/* loaded from: classes10.dex */
public class b implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WxaLuckyMoneyMoneyInputView f315945d;

    public b(WxaLuckyMoneyMoneyInputView wxaLuckyMoneyMoneyInputView) {
        this.f315945d = wxaLuckyMoneyMoneyInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        WxaLuckyMoneyMoneyInputView wxaLuckyMoneyMoneyInputView = this.f315945d;
        nj njVar = wxaLuckyMoneyMoneyInputView.f136343h;
        if (njVar != null) {
            njVar.E4(false, wxaLuckyMoneyMoneyInputView.getInputViewId());
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

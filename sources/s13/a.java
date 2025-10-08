package s13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.view.WxaLuckyMoneyTextInputView;
import com.tencent.mm.plugin.luckymoney.ui.nj;

/* loaded from: classes10.dex */
public class a implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ WxaLuckyMoneyTextInputView f351438d;

    public a(WxaLuckyMoneyTextInputView wxaLuckyMoneyTextInputView) {
        this.f351438d = wxaLuckyMoneyTextInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        WxaLuckyMoneyTextInputView wxaLuckyMoneyTextInputView = this.f351438d;
        nj njVar = wxaLuckyMoneyTextInputView.f136395f;
        if (njVar != null) {
            njVar.E4(true, wxaLuckyMoneyTextInputView.getInputViewId());
        }
    }
}

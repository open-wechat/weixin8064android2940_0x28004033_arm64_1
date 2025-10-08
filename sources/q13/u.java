package q13;

import android.text.SpannableString;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyMoneyInputView;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.wallet_core.ui.a4;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class u implements a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpannableString f332291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332292b;

    public u(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI, SpannableString spannableString) {
        this.f332292b = wxaLuckyMoneyPrepareUI;
        this.f332291a = spannableString;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = this.f332292b;
        int input = wxaLuckyMoneyPrepareUI.f136365n.getInput();
        double input2 = wxaLuckyMoneyPrepareUI.f136366o.getInput();
        n13.i iVar = n13.i.RANDOM_LUCK;
        wxaLuckyMoneyPrepareUI.f136364m = iVar;
        wxaLuckyMoneyPrepareUI.f136366o.setType(iVar);
        WxaLuckyMoneyMoneyInputView wxaLuckyMoneyMoneyInputView = wxaLuckyMoneyPrepareUI.f136366o;
        n13.h.GLOBAL.getClass();
        wxaLuckyMoneyMoneyInputView.setMaxAmount(2000.0d);
        wxaLuckyMoneyPrepareUI.f136366o.setTitle(wxaLuckyMoneyPrepareUI.getString(R.string.go8));
        wxaLuckyMoneyPrepareUI.f136366o.setShowGroupIcon(true);
        if (input2 > 0.0d && input > 0) {
            wxaLuckyMoneyPrepareUI.f136366o.setAmount(r1.o(input2 * input));
        }
        wxaLuckyMoneyPrepareUI.f136373v.setText(this.f332291a);
    }
}

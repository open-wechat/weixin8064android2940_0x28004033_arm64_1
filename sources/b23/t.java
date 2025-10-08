package b23;

import android.text.SpannableString;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.ui.a4;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class t implements a4 {

    /* renamed from: a */
    public final /* synthetic */ SpannableString f11318a;

    /* renamed from: b */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11319b;

    public t(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI, SpannableString spannableString) {
        this.f11319b = snsLuckyMoneyPrepareUI;
        this.f11318a = spannableString;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11319b;
        int input = snsLuckyMoneyPrepareUI.f137067h.getInput();
        double input2 = snsLuckyMoneyPrepareUI.f137068i.getInput();
        snsLuckyMoneyPrepareUI.A = 1;
        snsLuckyMoneyPrepareUI.f137068i.setType(1);
        snsLuckyMoneyPrepareUI.f137068i.setTitle(snsLuckyMoneyPrepareUI.getString(R.string.go8));
        snsLuckyMoneyPrepareUI.f137068i.setShowGroupIcon(true);
        if (input2 > 0.0d && input > 0) {
            snsLuckyMoneyPrepareUI.f137068i.setAmount(r1.o(input2 * input));
        }
        snsLuckyMoneyPrepareUI.f137068i.setMaxAmount(snsLuckyMoneyPrepareUI.F.f136957e);
        snsLuckyMoneyPrepareUI.f137075s.setText(this.f11318a);
        g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(snsLuckyMoneyPrepareUI.N6()), 2);
    }
}

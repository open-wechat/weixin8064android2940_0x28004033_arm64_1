package b23;

import android.text.SpannableString;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.ui.a4;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class s implements a4 {

    /* renamed from: a */
    public final /* synthetic */ SpannableString f11316a;

    /* renamed from: b */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11317b;

    public s(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI, SpannableString spannableString) {
        this.f11317b = snsLuckyMoneyPrepareUI;
        this.f11316a = spannableString;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11317b;
        int input = snsLuckyMoneyPrepareUI.f137067h.getInput();
        double input2 = snsLuckyMoneyPrepareUI.f137068i.getInput();
        snsLuckyMoneyPrepareUI.A = 0;
        snsLuckyMoneyPrepareUI.f137068i.setType(0);
        snsLuckyMoneyPrepareUI.f137068i.setShowGroupIcon(false);
        snsLuckyMoneyPrepareUI.f137068i.setTitle(snsLuckyMoneyPrepareUI.getString(R.string.go9));
        if (input2 > 0.0d && input > 0) {
            snsLuckyMoneyPrepareUI.f137068i.setAmount(r1.o(input2 / input));
        }
        snsLuckyMoneyPrepareUI.f137068i.setMaxAmount(snsLuckyMoneyPrepareUI.F.f136960h);
        snsLuckyMoneyPrepareUI.f137075s.setText(this.f11316a);
        g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(snsLuckyMoneyPrepareUI.N6()), 3);
    }
}

package b23;

import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class w implements d4 {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11322d;

    public w(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11322d = snsLuckyMoneyPrepareUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        double input;
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11322d;
        if (snsLuckyMoneyPrepareUI.f137068i.c() == 3 || snsLuckyMoneyPrepareUI.f137067h.c() == 3) {
            input = 0.0d;
        } else {
            int input2 = snsLuckyMoneyPrepareUI.f137067h.getInput();
            input = snsLuckyMoneyPrepareUI.f137068i.getInput();
            if (snsLuckyMoneyPrepareUI.A == 0) {
                input *= input2;
            }
        }
        if (input == 0.0d || input > snsLuckyMoneyPrepareUI.F.f136957e || snsLuckyMoneyPrepareUI.f137082z.c()) {
            snsLuckyMoneyPrepareUI.f137071o.setClickable(false);
            snsLuckyMoneyPrepareUI.f137071o.setEnabled(false);
        } else {
            snsLuckyMoneyPrepareUI.f137071o.setClickable(true);
            snsLuckyMoneyPrepareUI.f137071o.setEnabled(true);
        }
        m2.j("MicroMsg.LuckyMoneyPrepareUI", "onTimeExpired & check: amount=" + input + ", hasErr=" + snsLuckyMoneyPrepareUI.f137082z.c(), null);
        snsLuckyMoneyPrepareUI.I.e();
        return false;
    }
}

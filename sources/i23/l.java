package i23;

import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceLayout;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class l implements d4 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyVoiceLayout f266364d;

    public l(LuckyMoneyVoiceLayout luckyMoneyVoiceLayout) {
        this.f266364d = luckyMoneyVoiceLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        LuckyMoneyVoiceLayout luckyMoneyVoiceLayout = this.f266364d;
        wk.d dVar = luckyMoneyVoiceLayout.f138945f;
        if (dVar == null) {
            return true;
        }
        int iD = dVar.d();
        if (luckyMoneyVoiceLayout.f138950n == 2) {
            luckyMoneyVoiceLayout.getClass();
            luckyMoneyVoiceLayout.b(new k(luckyMoneyVoiceLayout, iD));
        }
        return true;
    }
}

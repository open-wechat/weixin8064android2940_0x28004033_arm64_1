package i23;

import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceLayout;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class m implements d4 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyVoiceLayout f266365d;

    public m(LuckyMoneyVoiceLayout luckyMoneyVoiceLayout) {
        this.f266365d = luckyMoneyVoiceLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        LuckyMoneyVoiceLayout luckyMoneyVoiceLayout = this.f266365d;
        long j16 = luckyMoneyVoiceLayout.f138948i;
        boolean z16 = x8.f182599a;
        luckyMoneyVoiceLayout.f138949m = System.currentTimeMillis() - j16;
        luckyMoneyVoiceLayout.getClass();
        return true;
    }
}

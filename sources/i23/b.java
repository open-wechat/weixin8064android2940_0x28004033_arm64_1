package i23;

import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceInputLayout;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public final class b implements d4 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyVoiceInputLayout f266352d;

    public b(LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout) {
        this.f266352d = luckyMoneyVoiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout = this.f266352d;
        gw0.d dVar = luckyMoneyVoiceInputLayout.f138935f;
        if (dVar == null) {
            return true;
        }
        kotlin.jvm.internal.o.d(dVar);
        int maxAmplitudeRate = dVar.getMaxAmplitudeRate();
        if (luckyMoneyVoiceInputLayout.getCurrentState() == 2) {
            luckyMoneyVoiceInputLayout.i(maxAmplitudeRate);
        }
        return true;
    }
}

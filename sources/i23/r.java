package i23;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUIV2;
import com.tencent.mm.plugin.luckymoney.ui.og;
import com.tencent.mm.plugin.luckymoney.ui.sg;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceTransLayout;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class r implements d4 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyVoiceTransLayout f266369d;

    public r(LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout) {
        this.f266369d = luckyMoneyVoiceTransLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        View view;
        LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout = this.f266369d;
        long j16 = luckyMoneyVoiceTransLayout.f138956q;
        boolean z16 = x8.f182599a;
        luckyMoneyVoiceTransLayout.f138957r = System.currentTimeMillis() - j16;
        n voiceListener = luckyMoneyVoiceTransLayout.getVoiceListener();
        if (voiceListener == null) {
            return true;
        }
        int i16 = (int) luckyMoneyVoiceTransLayout.f138957r;
        sg sgVar = (sg) voiceListener;
        m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onDetectProcess useTime:%s", Integer.valueOf(i16));
        if (i16 < 50000) {
            return true;
        }
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = sgVar.f138808a;
        if (!luckyMoneyNewYearSendUIV2.f137776x2.e() || (view = luckyMoneyNewYearSendUIV2.f137736i) == null) {
            return true;
        }
        view.post(new og(sgVar));
        return true;
    }
}

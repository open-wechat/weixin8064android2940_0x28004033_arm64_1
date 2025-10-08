package i23;

import com.tencent.mm.plugin.luckymoney.ui.jo;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceLayout;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyVoiceLayout f266359d;

    public i(LuckyMoneyVoiceLayout luckyMoneyVoiceLayout) {
        this.f266359d = luckyMoneyVoiceLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        jo joVar = this.f266359d.f138944e;
        joVar.f138462m = 2;
        joVar.invalidateSelf();
    }
}

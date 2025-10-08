package i23;

import com.tencent.mm.plugin.luckymoney.ui.jo;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceLayout;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f266360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyVoiceLayout f266361e;

    public j(LuckyMoneyVoiceLayout luckyMoneyVoiceLayout, boolean z16) {
        this.f266361e = luckyMoneyVoiceLayout;
        this.f266360d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        jo joVar = this.f266361e.f138944e;
        int i16 = joVar.f138460k + 1;
        joVar.f138460k = i16;
        joVar.f138459j = i16 >= 4;
        if (!this.f266360d) {
            joVar.f138462m = 3;
        }
        joVar.invalidateSelf();
    }
}

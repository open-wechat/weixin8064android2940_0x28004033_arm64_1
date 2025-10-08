package i23;

import com.tencent.mm.plugin.luckymoney.ui.jo;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceLayout;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f266362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyVoiceLayout f266363e;

    public k(LuckyMoneyVoiceLayout luckyMoneyVoiceLayout, int i16) {
        this.f266363e = luckyMoneyVoiceLayout;
        this.f266362d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        jo joVar = this.f266363e.f138944e;
        boolean z16 = false;
        if (this.f266362d < 28) {
            int i16 = joVar.f138460k + 1;
            joVar.f138460k = i16;
            if (i16 >= 4) {
                z16 = true;
            }
        } else {
            joVar.f138460k = 0;
        }
        joVar.f138459j = z16;
        joVar.invalidateSelf();
    }
}

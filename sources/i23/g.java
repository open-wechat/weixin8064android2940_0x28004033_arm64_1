package i23;

import com.tencent.mm.modelbase.e1;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class g implements e1 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyVoiceLayout f266357a;

    public g(LuckyMoneyVoiceLayout luckyMoneyVoiceLayout) {
        this.f266357a = luckyMoneyVoiceLayout;
    }

    @Override // com.tencent.mm.modelbase.e1
    public void a() {
        LuckyMoneyVoiceLayout luckyMoneyVoiceLayout = this.f266357a;
        m2.e("MicroMsg.LuckyMoneyVoiceLayout", "onError state:%s errState:%s", Integer.valueOf(luckyMoneyVoiceLayout.f138945f.getStatus()), Integer.valueOf(luckyMoneyVoiceLayout.f138945f.a()));
        luckyMoneyVoiceLayout.getClass();
    }
}

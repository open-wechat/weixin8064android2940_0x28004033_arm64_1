package i23;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceInputLayout;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public final class c extends q3 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyVoiceInputLayout f266353a;

    public c(LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout) {
        this.f266353a = luckyMoneyVoiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        a aVar;
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout = this.f266353a;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            Bundle data = msg.getData();
            data.getInt("localCode");
            data.getInt("errType");
            data.getInt("errCode");
            luckyMoneyVoiceInputLayout.getClass();
            return;
        }
        int i17 = luckyMoneyVoiceInputLayout.currentState;
        if (i17 != 2) {
            return;
        }
        if (i17 == 2 && (aVar = luckyMoneyVoiceInputLayout.voiceDetectListener) != null) {
            ((o) aVar).a();
        }
        luckyMoneyVoiceInputLayout.currentState = 3;
        q3 q3Var = luckyMoneyVoiceInputLayout.f138940n;
        q3Var.removeMessages(0);
        q3Var.sendEmptyMessageDelayed(0, luckyMoneyVoiceInputLayout.f138938i);
        q3Var.sendEmptyMessageDelayed(1, luckyMoneyVoiceInputLayout.f138939m);
        luckyMoneyVoiceInputLayout.e(false);
    }
}

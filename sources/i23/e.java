package i23;

import android.os.Message;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceInputLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public final class e extends q3 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyVoiceInputLayout f266355a;

    public e(LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout) {
        this.f266355a = luckyMoneyVoiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        LuckyMoneyVoiceInputLayout luckyMoneyVoiceInputLayout = this.f266355a;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            } else {
                m2.s("MicroMsg.LuckyMoneyVoiceInputLayout", "Recognized revealTime force finished %s", Integer.valueOf(luckyMoneyVoiceInputLayout.getCurrentState()));
            }
        }
        luckyMoneyVoiceInputLayout.getCurrentState();
        if (luckyMoneyVoiceInputLayout.getCurrentState() != 3) {
            return;
        }
        removeMessages(0);
        removeMessages(1);
        gw0.d dVar = luckyMoneyVoiceInputLayout.f138935f;
        if (dVar != null) {
            dVar.cancel(true);
        }
        if (luckyMoneyVoiceInputLayout.currentState == 1) {
            return;
        }
        luckyMoneyVoiceInputLayout.currentState = 1;
        luckyMoneyVoiceInputLayout.j();
        if (luckyMoneyVoiceInputLayout.voiceDetectListener != null) {
            m2.j("MicroMsg.LuckyMoneyVoiceTransLayout", "onStateReset, someone like prepare state", null);
        }
    }
}

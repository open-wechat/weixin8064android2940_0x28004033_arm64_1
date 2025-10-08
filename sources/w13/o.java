package w13;

import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class o implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388378d;

    public o(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388378d = luckyMoneyF2FQRCodeUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f388378d.doSceneProgress(new v13.e(), false);
        return true;
    }
}

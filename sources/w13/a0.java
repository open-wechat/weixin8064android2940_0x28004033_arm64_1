package w13;

import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FReceiveUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class a0 implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.protobuf.g f388340d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyF2FReceiveUI f388341e;

    public a0(LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI, com.tencent.mm.protobuf.g gVar) {
        this.f388341e = luckyMoneyF2FReceiveUI;
        this.f388340d = gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.plugin.wallet_core.utils.x xVar = (com.tencent.mm.plugin.wallet_core.utils.x) obj;
        long jLongValue = ((Long) obj2).longValue();
        LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI = this.f388341e;
        long j16 = luckyMoneyF2FReceiveUI.f136448z;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (jLongValue != j16) {
            m2.e("LuckyMoneyF2FReceiveUI", "unexpected halfpage callback", null);
        } else {
            luckyMoneyF2FReceiveUI.f136448z = 0L;
            if (xVar == com.tencent.mm.plugin.wallet_core.utils.x.f170962f) {
                luckyMoneyF2FReceiveUI.doSceneProgress(new v13.c(luckyMoneyF2FReceiveUI.f136437o, this.f388340d), true);
            } else {
                luckyMoneyF2FReceiveUI.finish();
            }
        }
        return f0Var;
    }
}

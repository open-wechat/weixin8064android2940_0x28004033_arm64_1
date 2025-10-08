package w13;

import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FReceiveUI;
import wq4.kt3;

/* loaded from: classes10.dex */
public class z implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a */
    public final /* synthetic */ v13.c f388402a;

    /* renamed from: b */
    public final /* synthetic */ LuckyMoneyF2FReceiveUI f388403b;

    public z(LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI, v13.c cVar) {
        this.f388403b = luckyMoneyF2FReceiveUI;
        this.f388402a = cVar;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        com.tencent.mm.protobuf.g gVar;
        int i16 = kt3Var.f403434e;
        LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI = this.f388403b;
        if (i16 != 2 || (gVar = this.f388402a.f377829x) == null) {
            luckyMoneyF2FReceiveUI.finish();
        } else {
            luckyMoneyF2FReceiveUI.doSceneProgress(new v13.c(luckyMoneyF2FReceiveUI.f136437o, gVar), true);
        }
    }
}

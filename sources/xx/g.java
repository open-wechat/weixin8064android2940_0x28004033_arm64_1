package xx;

import bv4.n0;
import com.tencent.mm.feature.ecs.gift.ui.EcsGiftSendThanksLogicUI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import ox.x1;
import ux.d1;

/* loaded from: classes.dex */
public final class g implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ EcsGiftSendThanksLogicUI f428146a;

    public g(EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI) {
        this.f428146a = ecsGiftSendThanksLogicUI;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("EcsGiftSendThanksLogicUI", "sendTanksPresent errType:" + i16 + " errCode:" + i17, null);
        ((d1) ((x1) n0.c(x1.class))).ga(true);
        EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI = this.f428146a;
        x0 x0VarB = us4.m.b(ecsGiftSendThanksLogicUI);
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, b0.f293133a, null, new f(ecsGiftSendThanksLogicUI, null), 2, null);
    }
}

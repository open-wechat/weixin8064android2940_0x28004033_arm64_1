package xx;

import com.tencent.mm.feature.ecs.gift.ui.EcsGiftSendThanksLogicUI;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.a50;

/* loaded from: classes.dex */
public final class j implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ EcsGiftSendThanksLogicUI f428149a;

    public j(EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI) {
        this.f428149a = ecsGiftSendThanksLogicUI;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("EcsGiftSendThanksLogicUI", "getPresentUserAttr errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.wechat.aff.proto.MmecGetPresentUserAttrResp");
        a50 a50Var = (a50) fVar;
        EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI = this.f428149a;
        if (i17 != 0 || i16 != 0) {
            int i18 = EcsGiftSendThanksLogicUI.f62189i;
            ecsGiftSendThanksLogicUI.G6();
        } else {
            if (a50Var.getBaseResponse().f403044d == 0) {
                ecsGiftSendThanksLogicUI.f62190f.postValue(a50Var);
                return;
            }
            m2.e("EcsGiftSendThanksLogicUI", "getPresentUserAttr resp error: " + a50Var.getBaseResponse().f403044d, null);
            int i19 = EcsGiftSendThanksLogicUI.f62189i;
            ecsGiftSendThanksLogicUI.G6();
        }
    }
}

package jr0;

import com.tencent.maas.camstudio.MJCamTemplateInfo;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f282830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282831e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(oh5.l lVar, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282830d = lVar;
        this.f282831e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p7(this.f282830d, this.f282831e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p7 p7Var = (p7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.l lVar = this.f282830d;
        MJCamTemplateInfo mJCamTemplateInfo = lVar != null ? (MJCamTemplateInfo) lVar.f319908e : null;
        boolean z16 = true;
        if (mJCamTemplateInfo != null) {
            mJCamTemplateInfo.getSupportedImportedAssetCount();
            if (mJCamTemplateInfo.getSupportedImportedAssetCount() != 0) {
                z16 = false;
            }
        }
        z7 z7Var = this.f282831e;
        if (z16) {
            ((ShootComposingPluginLayout) z7Var.f283094d).l0();
        } else {
            ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) z7Var.f283094d;
            shootComposingPluginLayout.n0();
            br0.e eVar = shootComposingPluginLayout.f65475w1;
            if (eVar.isShowing()) {
                eVar.dismiss();
            }
        }
        ((ShootComposingPluginLayout) z7Var.f283094d).e1(mJCamTemplateInfo);
        return oh5.f0.f319900a;
    }
}

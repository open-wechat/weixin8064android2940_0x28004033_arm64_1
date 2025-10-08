package js0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJBeautyAdjustmentDesc f283720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(m7 m7Var, MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, Continuation continuation) {
        super(2, continuation);
        this.f283719d = m7Var;
        this.f283720e = mJBeautyAdjustmentDesc;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s6(this.f283719d, this.f283720e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s6 s6Var = (s6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283719d.f283623d, "notifySCSelectBeautyParam, beautyDesc: presetID=" + this.f283720e.getPresetID() + ", skinSmoothness=" + this.f283720e.getSkinSmoothness() + ", twowayBrightRate=" + this.f283720e.getTwowayBrightRate() + ", faceSlimness=" + this.f283720e.getFaceSlimness() + ", eyeEnhancement=" + this.f283720e.getEyeEnhancement() + ", noseShrinkage=" + this.f283720e.getNoseShrinkage() + ", smileFoldReduction=" + this.f283720e.getSmileFoldReduction() + ", lipShape=" + this.f283720e.getLipShape() + ", eyeDistanceFactor=" + this.f283720e.getEyeDistanceFactor() + ", cheekboneShrinkage=" + this.f283720e.getCheekboneShrinkage() + ", innerEyeCorner=" + this.f283720e.getInnerEyeCorner(), null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283719d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.Y1(this.f283720e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283719d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}

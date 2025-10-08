package js0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJBeautyAdjustmentDesc f283529e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(m7 m7Var, MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, Continuation continuation) {
        super(2, continuation);
        this.f283528d = m7Var;
        this.f283529e = mJBeautyAdjustmentDesc;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h5(this.f283528d, this.f283529e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h5 h5Var = (h5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283528d.f283623d, "notifySCAdjustBeauty, beautyDesc: presetID=" + this.f283529e.getPresetID() + ", skinSmoothness=" + this.f283529e.getSkinSmoothness() + ", twowayBrightRate=" + this.f283529e.getTwowayBrightRate() + ", faceSlimness=" + this.f283529e.getFaceSlimness() + ", eyeEnhancement=" + this.f283529e.getEyeEnhancement() + ", noseShrinkage=" + this.f283529e.getNoseShrinkage() + ", smileFoldReduction=" + this.f283529e.getSmileFoldReduction() + ", lipShape=" + this.f283529e.getLipShape() + ", eyeDistanceFactor=" + this.f283529e.getEyeDistanceFactor() + ", cheekboneShrinkage=" + this.f283529e.getCheekboneShrinkage() + ", innerEyeCorner=" + this.f283529e.getInnerEyeCorner(), null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283528d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.n1(this.f283529e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283528d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}

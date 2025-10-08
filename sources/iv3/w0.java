package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273067d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f273068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f273069f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(q1 q1Var, Continuation continuation) {
        super(2, continuation);
        this.f273069f = q1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startCheckContinuousEnd$1");
        w0 w0Var = new w0(this.f273069f, continuation);
        w0Var.f273068e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startCheckContinuousEnd$1");
        return w0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startCheckContinuousEnd$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startCheckContinuousEnd$1");
        Object objInvokeSuspend = ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startCheckContinuousEnd$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startCheckContinuousEnd$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0056 -> B:15:0x005c). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startCheckContinuousEnd$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r12.f273067d
            r4 = 1
            if (r3 == 0) goto L24
            if (r3 != r4) goto L19
            java.lang.Object r3 = r12.f273068e
            kotlinx.coroutines.x0 r3 = (kotlinx.coroutines.x0) r3
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r12
            goto L5c
        L19:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r13
        L24:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.f273068e
            kotlinx.coroutines.x0 r13 = (kotlinx.coroutines.x0) r13
            long r5 = java.lang.System.currentTimeMillis()
            r3 = r13
            r13 = r12
        L31:
            iv3.l r7 = iv3.q1.Y
            java.lang.String r7 = "access$getContinuousEndTime$p"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            iv3.q1 r9 = r13.f273069f
            long r10 = r9.V
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            int r10 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r10 >= 0) goto L61
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            long r9 = r9.V
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            long r9 = r9 - r5
            r13.f273068e = r3
            r13.f273067d = r4
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r9, r13)
            if (r5 != r2) goto L5c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L5c:
            long r5 = java.lang.System.currentTimeMillis()
            goto L31
        L61:
            boolean r13 = kotlinx.coroutines.y0.h(r3)
            if (r13 == 0) goto Ld2
            java.lang.String r13 = "access$setContinuousCount$p"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r8)
            r9.N = r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r8)
            java.lang.String r13 = "getContinuousCountAnim"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r8)
            android.animation.ValueAnimator r2 = r9.M
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r8)
            if (r2 == 0) goto L80
            r2.end()
        L80:
            java.lang.String r13 = "getContinuousBreezeAnim"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r8)
            android.animation.ValueAnimator r2 = r9.L
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r8)
            if (r2 == 0) goto L8f
            r2.cancel()
        L8f:
            android.view.ViewGroup r13 = r9.G()
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r13 != 0) goto L98
            goto L9b
        L98:
            r13.setScaleX(r2)
        L9b:
            android.view.ViewGroup r13 = r9.G()
            if (r13 != 0) goto La2
            goto La5
        La2:
            r13.setScaleY(r2)
        La5:
            android.view.ViewGroup r13 = r9.H()
            if (r13 != 0) goto Lac
            goto Laf
        Lac:
            r13.setScaleX(r2)
        Laf:
            android.view.ViewGroup r13 = r9.H()
            if (r13 != 0) goto Lb6
            goto Lb9
        Lb6:
            r13.setScaleY(r2)
        Lb9:
            java.lang.String r13 = r9.j()
            r2 = 0
            java.lang.String r3 = "continuousLikeStateFlow startCheckContinuousEnd!"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r3, r2)
            kotlinx.coroutines.flow.i2 r13 = iv3.q1.y(r9)
            iv3.m r2 = new iv3.m
            r3 = 0
            r2.<init>(r4, r3, r3)
            kotlinx.coroutines.flow.g3 r13 = (kotlinx.coroutines.flow.g3) r13
            r13.i(r2)
        Ld2:
            oh5.f0 r13 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.w0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

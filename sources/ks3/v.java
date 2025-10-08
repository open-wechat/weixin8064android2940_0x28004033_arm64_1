package ks3;

import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f293999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdThumbPlayerVideoView f294000e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AdThumbPlayerVideoView adThumbPlayerVideoView, Continuation continuation) {
        super(2, continuation);
        this.f294000e = adThumbPlayerVideoView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$startProgress$1");
        v vVar = new v(this.f294000e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$startProgress$1");
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$startProgress$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$startProgress$1");
        Object objInvokeSuspend = ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$startProgress$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$startProgress$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:13:0x0032). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$startProgress$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r9.f293999d
            r4 = 1
            if (r3 == 0) goto L20
            if (r3 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            goto L32
        L15:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r10
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
        L24:
            r10.f293999d = r4
            r5 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r3 = kotlinx.coroutines.j1.b(r5, r10)
            if (r3 != r2) goto L32
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L32:
            int r3 = com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView.I
            java.lang.String r3 = "access$getPlayer$p"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r5)
            com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView r6 = r10.f294000e
            y64.c r7 = r6.f153295i
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r5)
            if (r7 == 0) goto L56
            y64.f0 r7 = (y64.f0) r7
            long r7 = r7.getCurrentPositionMs()
            r6.getProgressListener()
            ks3.u r3 = new ks3.u
            r3.<init>(r7)
            com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView.o(r6, r3)
            goto L24
        L56:
            oh5.f0 r10 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ks3.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

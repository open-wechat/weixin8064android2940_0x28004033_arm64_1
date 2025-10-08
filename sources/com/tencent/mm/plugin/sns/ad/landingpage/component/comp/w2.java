package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class w2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f153247d;

    /* renamed from: e, reason: collision with root package name */
    public int f153248e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k3 f153249f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(k3 k3Var, Continuation continuation) {
        super(2, continuation);
        this.f153249f = k3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBufferingMonitor$1");
        w2 w2Var = new w2(this.f153249f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBufferingMonitor$1");
        return w2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBufferingMonitor$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBufferingMonitor$1");
        Object objInvokeSuspend = ((w2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBufferingMonitor$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBufferingMonitor$1");
        return objInvokeSuspend;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0032 -> B:13:0x0038). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBufferingMonitor$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r11.f153248e
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L23
            if (r3 != r5) goto L18
            int r3 = r11.f153247d
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r11
            goto L38
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r12
        L23:
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r11
            r3 = r4
        L28:
            r12.f153247d = r3
            r12.f153248e = r5
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.j1.b(r6, r12)
            if (r6 != r2) goto L38
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L38:
            com.tencent.mm.plugin.sns.ad.landingpage.component.comp.k3 r6 = r12.f153249f
            boolean r7 = r6.Z()
            if (r7 == 0) goto L28
            r6.getClass()
            java.lang.String r7 = "getLifecycle"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            r7 = 0
            androidx.lifecycle.o r8 = r6.G
            if (r8 == 0) goto L57
            androidx.lifecycle.n r8 = r8.b()
            goto L58
        L57:
            r8 = r7
        L58:
            androidx.lifecycle.n r9 = androidx.lifecycle.n.RESUMED
            if (r8 != r9) goto L28
            java.lang.String r8 = com.tencent.mm.plugin.sns.ad.landingpage.component.comp.k3.O(r6)
            yt0.d r8 = yt0.c.d(r8)
            if (r8 != 0) goto L67
            goto L28
        L67:
            int r9 = r8.f439343e
            if (r9 <= 0) goto L9d
            int r10 = r8.f439339a
            if (r10 <= 0) goto L9d
            if (r9 < r10) goto L9d
            com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton r12 = r6.T()
            r12.setShowLoading(r4)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "all data buffered! "
            r12.<init>(r2)
            int r2 = r8.f439343e
            r12.append(r2)
            r2 = 32
            r12.append(r2)
            int r2 = r8.f439339a
            r12.append(r2)
            java.lang.String r12 = r12.toString()
            java.lang.String r2 = "MicroMsg.Sns.AdLandingMusicComponent"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r12, r7)
            oh5.f0 r12 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r12
        L9d:
            int r7 = r8.f439340b
            if (r3 == r7) goto Laa
            com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton r3 = r6.T()
            r3.setShowLoading(r4)
            r3 = r7
            goto Lb1
        Laa:
            com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton r6 = r6.T()
            r6.setShowLoading(r5)
        Lb1:
            int r6 = r8.f439343e
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            int r6 = r8.f439340b
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            int r6 = r8.f439339a
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.w2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f375689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f375690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ av3.b f375691f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f375692g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f375693h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(m2 m2Var, av3.b bVar, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f375690e = m2Var;
        this.f375691f = bVar;
        this.f375692g = i16;
        this.f375693h = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onVideoEvent$1");
        a2 a2Var = new a2(this.f375690e, this.f375691f, this.f375692g, this.f375693h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onVideoEvent$1");
        return a2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onVideoEvent$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onVideoEvent$1");
        Object objInvokeSuspend = ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onVideoEvent$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onVideoEvent$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0090  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onVideoEvent$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r13.f375689d
            oh5.f0 r4 = oh5.f0.f319900a
            r5 = 1
            if (r3 == 0) goto L22
            if (r3 != r5) goto L17
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9a
        L17:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r14
        L22:
            kotlin.ResultKt.throwOnFailure(r14)
            uu3.m2 r14 = r13.f375690e
            java.lang.String r3 = r14.j()
            r6 = 0
            java.lang.String r7 = "the video event it is going to send"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r6)
            java.lang.String r3 = "access$getTemplateEventHelper$p"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r6)
            r13.f375689d = r5
            uu3.z2 r14 = r14.K
            r14.getClass()
            java.lang.String r3 = "emitVideoEvent"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEventHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r5)
            av3.b r6 = av3.b.f9642g
            av3.b r7 = r13.f375691f
            if (r7 != r6) goto L90
            kotlinx.coroutines.flow.h2 r14 = r14.f376103a
            uu3.x2 r12 = new uu3.x2
            r7 = 0
            java.lang.String r8 = "onPlayEnd"
            java.lang.Integer r6 = new java.lang.Integer
            int r9 = r13.f375692g
            r6.<init>(r9)
            oh5.l r9 = new oh5.l
            java.lang.String r10 = "video_duration"
            r9.<init>(r10, r6)
            java.lang.Integer r6 = new java.lang.Integer
            int r10 = r13.f375693h
            r6.<init>(r10)
            oh5.l r10 = new oh5.l
            java.lang.String r11 = "video_progress"
            r10.<init>(r11, r6)
            oh5.l[] r6 = new oh5.l[]{r9, r10}
            java.util.Map r9 = ph5.c1.j(r6)
            r10 = 1
            r11 = 0
            r6 = r12
            r6.<init>(r7, r8, r9, r10, r11)
            kotlinx.coroutines.flow.p2 r14 = (kotlinx.coroutines.flow.p2) r14
            java.lang.Object r14 = r14.emit(r12, r13)
            if (r14 != r2) goto L90
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r5)
            goto L94
        L90:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r5)
            r14 = r4
        L94:
            if (r14 != r2) goto L9a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L9a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.a2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

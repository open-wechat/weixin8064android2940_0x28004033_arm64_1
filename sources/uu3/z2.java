package uu3;

/* loaded from: classes4.dex */
public final class z2 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.flow.h2 f376103a = kotlinx.coroutines.flow.q2.b(0, 0, null, 7, null);

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlinx.coroutines.flow.k r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            java.lang.String r0 = "collect"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEventHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r9 instanceof uu3.y2
            if (r2 == 0) goto L1a
            r2 = r9
            uu3.y2 r2 = (uu3.y2) r2
            int r3 = r2.f376090f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f376090f = r3
            goto L1f
        L1a:
            uu3.y2 r2 = new uu3.y2
            r2.<init>(r7, r9)
        L1f:
            java.lang.Object r9 = r2.f376088d
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f376090f
            r5 = 1
            if (r4 == 0) goto L39
            if (r4 == r5) goto L35
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L63
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r4 = "collect is called, "
            r9.<init>(r4)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            r4 = 0
            java.lang.String r6 = "SnsAd.TemplateEventHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r9, r4)
            kotlinx.coroutines.flow.h2 r9 = r7.f376103a
            r2.f376090f = r5
            kotlinx.coroutines.flow.p2 r9 = (kotlinx.coroutines.flow.p2) r9
            r9.getClass()
            java.lang.Object r8 = kotlinx.coroutines.flow.p2.k(r9, r8, r2)
            if (r8 != r3) goto L63
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L63:
            oh5.d r8 = new oh5.d
            r8.<init>()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.z2.a(kotlinx.coroutines.flow.k, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

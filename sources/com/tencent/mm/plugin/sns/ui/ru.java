package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class ru extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uu f160484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f160485e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru(uu uuVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f160484d = uuVar;
        this.f160485e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1$1");
        ru ruVar = new ru(this.f160484d, this.f160485e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1$1");
        return ruVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1$1");
        ru ruVar = (ru) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ruVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1$1");
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.ArrayList r14 = new java.util.ArrayList
            java.lang.String r2 = "access$getSlotSnsList$p"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            com.tencent.mm.plugin.sns.ui.uu r4 = r13.f160484d
            java.util.ArrayList r5 = r4.f160728e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            r14.<init>(r5)
            java.lang.String r5 = "checkIsChange"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            java.util.ArrayList r6 = r13.f160485e
            java.lang.String r7 = "list"
            kotlin.jvm.internal.o.g(r6, r7)
            int r7 = r6.size()
            java.util.ArrayList r8 = r4.f160728e
            int r8 = r8.size()
            r9 = 0
            if (r7 == r8) goto L3d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
            goto L6a
        L3d:
            java.util.Iterator r7 = r6.iterator()
            r8 = 0
            r10 = r8
        L43:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L72
            java.lang.Object r11 = r7.next()
            int r12 = r10 + 1
            if (r10 < 0) goto L6e
            com.tencent.mm.plugin.sns.storage.SnsInfo r11 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r11
            java.lang.Object r10 = r14.get(r10)
            com.tencent.mm.plugin.sns.storage.SnsInfo r10 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r10
            java.lang.String r10 = r10.getSnsId()
            java.lang.String r11 = r11.getSnsId()
            boolean r10 = kotlin.jvm.internal.o.b(r10, r11)
            if (r10 != 0) goto L6c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
        L6a:
            r8 = 1
            goto L75
        L6c:
            r10 = r12
            goto L43
        L6e:
            ph5.c0.p()
            throw r9
        L72:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
        L75:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r5 = "loadSlotData >> "
            r14.<init>(r5)
            int r5 = r6.size()
            r14.append(r5)
            java.lang.String r5 = " isChange: "
            r14.append(r5)
            r14.append(r8)
            java.lang.String r14 = r14.toString()
            java.lang.String r5 = "MicroMsg.SnsUserStarSlotHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r14, r9)
            java.lang.String r14 = "access$setSlotSnsList$p"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r14, r3)
            r4.f160728e = r6
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r14, r3)
            if (r8 == 0) goto Lb6
            java.lang.String r14 = "access$getSlotAdapter$p"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r14, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r14, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.util.ArrayList r14 = r4.f160728e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            fy3.y r2 = r4.f160727d
            r2.v(r14)
        Lb6:
            oh5.f0 r14 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.ru.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

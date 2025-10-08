package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class su extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f160624d;

    /* renamed from: e */
    public final /* synthetic */ uu f160625e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su(uu uuVar, Continuation continuation) {
        super(2, continuation);
        this.f160625e = uuVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
        su suVar = new su(this.f160625e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
        return suVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
        Object objInvokeSuspend = ((su) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f160624d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            uu uuVar = this.f160625e;
            uuVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            SnsMethodCalculate.markStartTimeMs("getSlotItemNum", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
            Activity context = uuVar.f160724a;
            kotlin.jvm.internal.o.g(context, "context");
            int i17 = pq3.n4.f330025b;
            if (i17 != 0) {
                SnsMethodCalculate.markEndTimeMs("getSlotItemNum", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
            } else {
                int iB = com.tencent.mm.ui.qg.a(context).f196354a - is4.a.b(context, 120);
                pq3.n4.f330025b = iB / (com.tencent.mm.plugin.sns.model.l4.Wc() + is4.a.b(context, 4));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarHelper", "getSlotItemNum >> " + pq3.n4.f330025b + ", " + iB, null);
                if (pq3.n4.f330025b == 0) {
                    pq3.n4.f330025b = 3;
                }
                i17 = pq3.n4.f330025b;
                int i18 = pq3.n4.f330026c;
                if (i17 > i18) {
                    SnsMethodCalculate.markEndTimeMs("getSlotItemNum", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
                    i17 = i18;
                } else {
                    SnsMethodCalculate.markEndTimeMs("getSlotItemNum", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$setSlotItemNum$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            uuVar.f160730g = i17;
            SnsMethodCalculate.markEndTimeMs("access$setSlotItemNum$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            StringBuilder sb6 = new StringBuilder("loadSlotData >> ");
            SnsMethodCalculate.markStartTimeMs("access$getSlotItemNum$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            int i19 = uuVar.f160730g;
            SnsMethodCalculate.markEndTimeMs("access$getSlotItemNum$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            sb6.append(i19);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", sb6.toString(), null);
            cy3.e eVar = cy3.e.f206849a;
            String strA = uuVar.a();
            SnsMethodCalculate.markStartTimeMs("access$getSlotItemNum$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            int i26 = uuVar.f160730g;
            SnsMethodCalculate.markEndTimeMs("access$getSlotItemNum$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            ArrayList arrayListH = eVar.h(strA, i26);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            ru ruVar = new ru(uuVar, arrayListH, null);
            this.f160624d = 1;
            if (kotlinx.coroutines.l.g(f3Var, ruVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$loadSlotData$1");
        return f0Var;
    }
}

package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.n2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rg0.j1;
import wq4.sy5;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v f161547d;

    /* renamed from: e */
    public final /* synthetic */ sy5 f161548e;

    /* renamed from: f */
    public final /* synthetic */ List f161549f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar, sy5 sy5Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f161547d = vVar;
        this.f161548e = sy5Var;
        this.f161549f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$3");
        o oVar = new o(this.f161547d, this.f161548e, this.f161549f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$3");
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$3");
        Object objInvokeSuspend = ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$3");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$3");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long longExtra = this.f161547d.getIntent().getLongExtra("key_ws_feed_id", 0L);
        n2 n2VarX0 = l4.jd().x0(longExtra);
        this.f161548e.f410291d.clear();
        this.f161548e.f410291d.addAll(this.f161549f);
        n2VarX0.field_groupStrcut = this.f161548e.toByteArray();
        boolean z16 = false;
        l4.jd().update(n2VarX0, new String[0]);
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        pz3.f fVar = (pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class);
        SnsMethodCalculate.markStartTimeMs("forceUpdateTimeline$default", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        kt4.b eventID = kt4.b.f294021d;
        SnsMethodCalculate.markStartTimeMs("forceUpdateTimeline", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        kotlin.jvm.internal.o.g(eventID, "eventID");
        nz3.p pVarM3 = fVar.M3(longExtra);
        if (pVarM3 == null) {
            SnsMethodCalculate.markEndTimeMs("forceUpdateTimeline", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("setForceUpdateFlag", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
            pVarM3.L1 = jCurrentTimeMillis;
            SnsMethodCalculate.markEndTimeMs("setForceUpdateFlag", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
            fVar.U3(pVarM3, eventID);
            SnsMethodCalculate.markEndTimeMs("forceUpdateTimeline", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("forceUpdateTimeline$default", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        Boolean boolValueOf = Boolean.valueOf(z16);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$3");
        return boolValueOf;
    }
}

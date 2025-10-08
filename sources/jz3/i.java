package jz3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ s12 f285001d;

    /* renamed from: e */
    public final /* synthetic */ a0 f285002e;

    /* renamed from: f */
    public final /* synthetic */ nz3.p f285003f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(s12 s12Var, a0 a0Var, nz3.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f285001d = s12Var;
        this.f285002e = a0Var;
        this.f285003f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2");
        i iVar = new i(this.f285001d, this.f285002e, this.f285003f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2");
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2");
        i iVar = (i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Long lH;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s12 s12Var = this.f285001d;
        String string = s12Var.getString(0);
        long jLongValue = (string == null || (lH = wk5.h0.h(string)) == null) ? 0L : lH.longValue();
        int integer = s12Var.getInteger(13);
        a0 a0Var = this.f285002e;
        a0Var.x("MicroMsg.Improve.FinderLiveTimelineItem", "checkLiveStatus thisLiveId:" + jLongValue + " originStatus:" + integer);
        s12 s12Var2 = this.f285001d;
        h hVar = new h(s12Var2, this.f285002e, this.f285003f, jLongValue, integer);
        boolean z16 = ((jp1) s12Var2.getCustom(24)) == null;
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0 x0Var = (s00.x0) mVarC;
        Context context = a0Var.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        xb5.d dVar = xb5.d.f422270e;
        s00.x0.g9(x0Var, jLongValue, z16, mMActivity, hVar, 2, null, null, null, 224, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2");
        return f0Var;
    }
}

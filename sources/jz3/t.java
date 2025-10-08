package jz3;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.s12;

/* loaded from: classes4.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a0 f285109d;

    /* renamed from: e */
    public final /* synthetic */ s12 f285110e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var, s12 s12Var, Continuation continuation) {
        super(2, continuation);
        this.f285109d = a0Var;
        this.f285110e = s12Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$needUpdate$1");
        t tVar = new t(this.f285109d, this.f285110e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$needUpdate$1");
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException, IOException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$needUpdate$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$needUpdate$1");
        Object objInvokeSuspend = ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$needUpdate$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$needUpdate$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException, IOException {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$needUpdate$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = a0.H1;
        SnsMethodCalculate.markStartTimeMs("updateLiveTag$default", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        this.f285109d.e0(this.f285110e, null);
        SnsMethodCalculate.markEndTimeMs("updateLiveTag$default", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$needUpdate$1");
        return bool;
    }
}

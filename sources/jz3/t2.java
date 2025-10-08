package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import f74.w4;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.q84;
import wq4.r50;
import wq4.rh4;

/* loaded from: classes4.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a3 f285116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(a3 a3Var, Continuation continuation) {
        super(2, continuation);
        this.f285116d = a3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
        t2 t2Var = new t2(this.f285116d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
        return t2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Exception {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
        Object objInvokeSuspend = ((t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Exception {
        nz3.p pVarK;
        r50 r50Var;
        LinkedList linkedList;
        wq4.q1 q1Var;
        wq4.m1 m1Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a3 a3Var = this.f285116d;
        pz3.a data = a3Var.getData();
        if (data == null || (pVarK = data.k()) == null) {
            Boolean bool = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
            return bool;
        }
        TimeLineObject timeLineObjectM1 = pVarK.m1();
        r50 r50Var2 = timeLineObjectM1.ContentObj;
        if (r50Var2 == null) {
            Boolean bool2 = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
            return bool2;
        }
        if (r50Var2.f408762w == null) {
            r50Var2.f408762w = new rh4();
        }
        rh4 rh4Var = timeLineObjectM1.ContentObj.f408762w;
        int i16 = a3.f284911v1;
        SnsMethodCalculate.markStartTimeMs("access$fillLocalShareMusicObject", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        a3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("fillLocalShareMusicObject", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        if (rh4Var != null && (r50Var = timeLineObjectM1.ContentObj) != null && (linkedList = r50Var.f408750h) != null && !linkedList.isEmpty()) {
            q84 q84Var = (q84) timeLineObjectM1.ContentObj.f408750h.get(0);
            if (x8.K0(rh4Var.getString(14))) {
                rh4Var.set(14, q84Var.f408108o);
            }
            if (x8.K0(rh4Var.getString(4))) {
                rh4Var.set(4, q84Var.f408101f);
            }
            if (x8.K0(rh4Var.getString(15))) {
                rh4Var.set(15, q84Var.Q);
            }
            if (x8.K0(rh4Var.getString(16))) {
                rh4Var.set(16, q84Var.P);
            }
            if (x8.K0(rh4Var.getString(6)) && (q1Var = timeLineObjectM1.actionInfo) != null && (m1Var = q1Var.f407899m) != null) {
                rh4Var.set(6, m1Var.f404580f);
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillLocalShareMusicObject", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("access$fillLocalShareMusicObject", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        LinkedList linkedList2 = timeLineObjectM1.ContentObj.f408750h;
        a3.R(a3Var, timeLineObjectM1, linkedList2 != null ? (q84) ph5.n0.X(linkedList2) : null, timeLineObjectM1.ContentObj.f408762w.getInteger(18) > 0 ? w4.b(timeLineObjectM1.ContentObj.f408762w.getString(19)) : null);
        Boolean bool3 = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$loadCustomItemInfo$2");
        return bool3;
    }
}

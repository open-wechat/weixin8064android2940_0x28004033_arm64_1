package jz3;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.io.IOException;
import wq4.jp1;
import wq4.r50;
import wq4.s12;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f285140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jp1 f285141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f285142f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s12 f285143g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var, jp1 jp1Var, int i16, s12 s12Var) {
        super(0);
        this.f285140d = a0Var;
        this.f285141e = jp1Var;
        this.f285142f = i16;
        this.f285143g = s12Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, IOException {
        nz3.p pVarK;
        TimeLineObject timeLineObjectM1;
        r50 r50Var;
        s12 s12Var;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$2$1");
        String str = "onLiveFinish: update ui, liveId=" + this.f285141e.getLong(0) + ", position=" + this.f285142f + ", feedId=" + this.f285143g.getString(2);
        a0 a0Var = this.f285140d;
        a0Var.x("MicroMsg.Improve.FinderLiveTimelineItem", str);
        pz3.a data = a0Var.getData();
        if (data != null && (pVarK = data.k()) != null && (timeLineObjectM1 = pVarK.m1()) != null && (r50Var = timeLineObjectM1.ContentObj) != null && (s12Var = r50Var.f408758s) != null) {
            s12Var.set(13, 2);
            jp1 jp1Var = (jp1) s12Var.getCustom(24);
            if (jp1Var != null) {
                jp1Var.set(2, 2);
            }
            SnsMethodCalculate.markStartTimeMs("updateLiveTag$default", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            a0Var.e0(s12Var, null);
            SnsMethodCalculate.markEndTimeMs("updateLiveTag$default", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        }
        SnsMethodCalculate.markStartTimeMs("access$stopAutoPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        a0Var.d0();
        SnsMethodCalculate.markEndTimeMs("access$stopAutoPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$2$1");
        return f0Var;
    }
}

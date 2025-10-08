package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes4.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a0 f285176d;

    /* renamed from: e */
    public final /* synthetic */ jp1 f285177e;

    /* renamed from: f */
    public final /* synthetic */ int f285178f;

    /* renamed from: g */
    public final /* synthetic */ s12 f285179g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, jp1 jp1Var, int i16, s12 s12Var) {
        super(0);
        this.f285176d = a0Var;
        this.f285177e = jp1Var;
        this.f285178f = i16;
        this.f285179g = s12Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$2");
        ah0.v.V(new w(this.f285176d, this.f285177e, this.f285178f, this.f285179g));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$2");
        return f0Var;
    }
}

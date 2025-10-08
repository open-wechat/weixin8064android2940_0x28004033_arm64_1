package jz3;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import wq4.a21;
import wq4.s12;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f284971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s12 f284972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f284973f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f284974g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a0 a0Var, s12 s12Var, Object obj, int i16) {
        super(0);
        this.f284971d = a0Var;
        this.f284972e = s12Var;
        this.f284973f = obj;
        this.f284974g = i16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, IOException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2$statusCallBack$1$onLiveStatusCallback$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2$statusCallBack$1$onLiveStatusCallback$3");
        a0 a0Var = this.f284971d;
        a0Var.x("MicroMsg.Improve.FinderLiveTimelineItem", "checkLiveStatus --> updateLiveTag");
        Object obj = this.f284973f;
        a21 a21Var = obj instanceof a21 ? (a21) obj : null;
        SnsMethodCalculate.markStartTimeMs("access$updateLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        a0Var.e0(this.f284972e, a21Var);
        SnsMethodCalculate.markEndTimeMs("access$updateLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        SnsMethodCalculate.markStartTimeMs("access$getShouldPlayLive$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        boolean z16 = a0Var.G1;
        SnsMethodCalculate.markEndTimeMs("access$getShouldPlayLive$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        int i16 = this.f284974g;
        if (z16 && i16 == 1) {
            SnsMethodCalculate.markStartTimeMs("access$getPlayPos$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            int i17 = a0Var.F1;
            SnsMethodCalculate.markEndTimeMs("access$getPlayPos$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            a0Var.d(null, i17);
        } else if (i16 == 2) {
            a0Var.stop();
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2$statusCallBack$1$onLiveStatusCallback$3");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2$statusCallBack$1$onLiveStatusCallback$3");
        return f0Var;
    }
}

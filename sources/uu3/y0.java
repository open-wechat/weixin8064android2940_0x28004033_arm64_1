package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y0 implements av3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f376084a;

    public y0(z0 z0Var) {
        this.f376084a = z0Var;
    }

    @Override // av3.c
    public final void a(View view, av3.b event, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$videoCallbackListener$1");
        kotlin.jvm.internal.o.g(event, "event");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$Companion");
        StringBuilder sb6 = new StringBuilder("the video call back ");
        sb6.append(event);
        sb6.append(", duration: ");
        sb6.append(i16);
        sb6.append(", progress: ");
        sb6.append(i17);
        sb6.append(", component is ");
        z0 z0Var = this.f376084a;
        sb6.append(z0Var.I());
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.TimeLineItem", sb6.toString(), null);
        m2 m2VarI = z0Var.I();
        if (m2VarI != null) {
            m2VarI.U(event, i16, i17);
        }
        SnsMethodCalculate.markStartTimeMs("access$hasEndCover", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markStartTimeMs("hasEndCover", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        boolean z16 = z0Var.C;
        SnsMethodCalculate.markEndTimeMs("hasEndCover", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("access$hasEndCover", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        if (z16 && event == av3.b.f9642g && (view instanceof OnlineVideoView)) {
            ((OnlineVideoView) view).C();
        }
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$videoCallbackListener$1");
    }
}

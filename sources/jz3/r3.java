package jz3;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r3 extends i2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.TextImproveTimelineItem");
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.TextImproveTimelineItem");
        return bool;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.TextImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.TextImproveTimelineItem");
        return 6;
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.TextImproveTimelineItem");
        oh5.l lVar = new oh5.l(new View(getContext()), new ConstraintLayout.LayoutParams(-2, -2));
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.TextImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.TextImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.TextImproveTimelineItem");
        return "TextImproveTimelineItem";
    }
}

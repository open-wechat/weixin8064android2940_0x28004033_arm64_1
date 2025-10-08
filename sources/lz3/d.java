package lz3;

import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveItemFooter f301543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ImproveItemFooter improveItemFooter) {
        super(0);
        this.f301543d = improveItemFooter;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$exportVideoIndicatorLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$exportVideoIndicatorLayout$2");
        VideoExportStateView videoExportStateView = new VideoExportStateView(this.f301543d.getContext());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$exportVideoIndicatorLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$exportVideoIndicatorLayout$2");
        return videoExportStateView;
    }
}

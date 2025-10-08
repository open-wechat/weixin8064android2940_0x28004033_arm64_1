package mz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ VideoExportStateView f307839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(VideoExportStateView videoExportStateView) {
        super(0);
        this.f307839d = videoExportStateView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$progressView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$progressView$2");
        RoundProgressBtn roundProgressBtn = (RoundProgressBtn) this.f307839d.findViewById(R.id.sua);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$progressView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$progressView$2");
        return roundProgressBtn;
    }
}

package mz3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ VideoExportStateView f307850d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(VideoExportStateView videoExportStateView) {
        super(0);
        this.f307850d = videoExportStateView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$wordingView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$wordingView$2");
        TextView textView = (TextView) this.f307850d.findViewById(R.id.suc);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$wordingView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$wordingView$2");
        return textView;
    }
}

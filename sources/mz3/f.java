package mz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ VideoExportStateView f307845d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(VideoExportStateView videoExportStateView) {
        super(0);
        this.f307845d = videoExportStateView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$successView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$successView$2");
        WeImageView weImageView = (WeImageView) this.f307845d.findViewById(R.id.sub);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$successView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$successView$2");
        return weImageView;
    }
}

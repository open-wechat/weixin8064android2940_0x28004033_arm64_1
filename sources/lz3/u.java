package lz3;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveItemFooter f301570d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ImproveItemFooter improveItemFooter) {
        super(0);
        this.f301570d = improveItemFooter;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$postSecurityPassLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$postSecurityPassLayout$2");
        LinearLayout linearLayout = new LinearLayout(this.f301570d.getContext());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$postSecurityPassLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$postSecurityPassLayout$2");
        return linearLayout;
    }
}

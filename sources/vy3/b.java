package vy3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveSnsJankUI f387205d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ImproveSnsJankUI improveSnsJankUI) {
        super(0);
        this.f387205d = improveSnsJankUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$recycleView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$recycleView$2");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) this.f387205d.findViewById(R.id.hbs);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$recycleView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$recycleView$2");
        return wxRecyclerView;
    }
}

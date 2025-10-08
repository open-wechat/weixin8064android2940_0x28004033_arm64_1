package bz3;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ImproveHeaderUIC improveHeaderUIC) {
        super(0);
        this.f18782d = improveHeaderUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$errorPostHandle$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$errorPostHandle$2");
        ImproveHeaderUIC improveHeaderUIC = this.f18782d;
        x0 lifecycleScope = improveHeaderUIC.getLifecycleScope();
        View viewFindViewById = ImproveHeaderUIC.access$getHeadLayout(improveHeaderUIC).findViewById(R.id.hbu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        e eVar = new e(lifecycleScope, (LinearLayout) viewFindViewById);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$errorPostHandle$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$errorPostHandle$2");
        return eVar;
    }
}

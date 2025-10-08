package p04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f323578d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(0);
        this.f323578d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector$selectVisibleGroupHeaders$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector$selectVisibleGroupHeaders$2");
        List listC = this.f323578d.c();
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector$selectVisibleGroupHeaders$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector$selectVisibleGroupHeaders$2");
        return listC;
    }
}

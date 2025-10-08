package lz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ nz3.p f301566d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(nz3.p pVar) {
        super(1);
        this.f301566d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$1");
        Long l16 = (Long) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$1");
        Boolean boolValueOf = Boolean.valueOf(l16 != null && l16.longValue() == this.f301566d.G0());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$1");
        return boolValueOf;
    }
}

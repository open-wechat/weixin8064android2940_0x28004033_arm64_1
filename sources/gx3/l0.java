package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes15.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f256878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(a aVar) {
        super(1);
        this.f256878d = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2$1$1");
        Boolean boolValueOf = Boolean.valueOf(kotlin.jvm.internal.o.b(((a) obj).a(), this.f256878d.a()));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2$1$1");
        return boolValueOf;
    }
}

package i04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes11.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsJankActivity f266004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(SnsJankActivity snsJankActivity) {
        super(0);
        this.f266004d = snsJankActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$refreshRate$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$refreshRate$2");
        Float fValueOf = Float.valueOf(this.f266004d.getWindowManager().getDefaultDisplay().getRefreshRate());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$refreshRate$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$refreshRate$2");
        return fValueOf;
    }
}

package vy3;

import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveSnsJankUI f387206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ImproveSnsJankUI improveSnsJankUI) {
        super(0);
        this.f387206d = improveSnsJankUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$refreshRate$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$refreshRate$2");
        Float fValueOf = Float.valueOf(this.f387206d.getWindowManager().getDefaultDisplay().getRefreshRate());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$refreshRate$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$refreshRate$2");
        return fValueOf;
    }
}

package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f306583d;

    public a0(b0 b0Var) {
        this.f306583d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
        b0 b0Var = this.f306583d;
        boolean z16 = b0Var.f306613a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
        if (!z16) {
            b0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("calc", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
            b0Var.a(false);
            SnsMethodCalculate.markEndTimeMs("calc", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic$1");
    }
}

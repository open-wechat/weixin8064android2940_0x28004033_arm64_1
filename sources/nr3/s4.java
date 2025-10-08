package nr3;

import android.os.CountDownTimer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s4 extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final t4 f313842a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f313843b;

    /* JADX WARN: Illegal instructions before constructor call */
    public s4(t4 t4Var, long j16) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
        int i16 = t4Var.f313856c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
        super(j16, i16);
        this.f313843b = false;
        this.f313842a = t4Var;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer$Impl");
        this.f313843b = true;
        t4 t4Var = this.f313842a;
        if (t4Var != null) {
            t4Var.a(0L);
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer$Impl");
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        SnsMethodCalculate.markStartTimeMs("onTick", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer$Impl");
        t4 t4Var = this.f313842a;
        if (t4Var != null) {
            t4Var.a(j16);
        }
        SnsMethodCalculate.markEndTimeMs("onTick", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer$Impl");
    }
}

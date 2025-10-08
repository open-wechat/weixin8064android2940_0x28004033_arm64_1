package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public abstract class t4 {

    /* renamed from: a */
    public final long f313854a;

    /* renamed from: b */
    public final long f313855b;

    /* renamed from: c */
    public final int f313856c = 1000;

    /* renamed from: d */
    public s4 f313857d;

    /* renamed from: e */
    public r4 f313858e;

    public t4(long j16, long j17) {
        this.f313854a = j16;
        this.f313855b = j17;
    }

    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("onTick", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
        r4 r4Var = this.f313858e;
        if (r4Var != null) {
            nv3.c cVar = (nv3.c) r4Var;
            SnsMethodCalculate.markStartTimeMs("onCountDownTick", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
            bv3.e0 e0VarD = bv3.f0.d(j16, cVar.f314829b);
            WeakReference weakReference = cVar.f314830c;
            nv3.d dVar = weakReference != null ? (nv3.d) weakReference.get() : null;
            if (dVar != null) {
                dVar.a(j16, e0VarD);
            }
            SnsMethodCalculate.markEndTimeMs("onCountDownTick", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
        }
        SnsMethodCalculate.markEndTimeMs("onTick", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
    }
}

package nv3;

import bv3.f0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import nr3.s4;
import nr3.t4;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final d f314827a;

    public a(d dVar) {
        this.f314827a = dVar;
    }

    public void a(e eVar) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("startCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewHelper");
        d dVar = this.f314827a;
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("startCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewHelper");
            return;
        }
        e countDownVM = dVar.getCountDownVM();
        if (countDownVM != null && countDownVM != eVar) {
            b(countDownVM);
        }
        if (eVar != null) {
            c cVar = (c) eVar;
            SnsMethodCalculate.markStartTimeMs("setCountDownView", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
            cVar.f314830c = new WeakReference(dVar);
            SnsMethodCalculate.markEndTimeMs("setCountDownView", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
            SnsMethodCalculate.markStartTimeMs("startCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
            t4 t4Var = cVar.f314828a;
            t4Var.getClass();
            SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
            b bVar = (b) t4Var;
            SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel$1");
            boolean zC = f0.c(bVar.f313854a, bVar.f313855b);
            SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel$1");
            if (zC) {
                s4 s4Var = t4Var.f313857d;
                if (s4Var != null) {
                    SnsMethodCalculate.markStartTimeMs("isFinished", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer$Impl");
                    boolean z16 = s4Var.f313843b;
                    SnsMethodCalculate.markEndTimeMs("isFinished", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer$Impl");
                    if (!z16) {
                        t4Var.f313857d.cancel();
                        t4Var.f313857d = null;
                    }
                }
                t4Var.f313858e = cVar;
                SnsMethodCalculate.markStartTimeMs("remaining", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
                SnsMethodCalculate.markStartTimeMs("getCurrentTimeMillis", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel$1");
                long jB = f0.b();
                SnsMethodCalculate.markEndTimeMs("getCurrentTimeMillis", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel$1");
                if (jB >= t4Var.f313854a) {
                    j16 = t4Var.f313855b - jB;
                    SnsMethodCalculate.markEndTimeMs("remaining", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
                } else {
                    SnsMethodCalculate.markEndTimeMs("remaining", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
                    j16 = -1;
                }
                if (j16 > 0) {
                    s4 s4Var2 = new s4(t4Var, j16);
                    t4Var.f313857d = s4Var2;
                    s4Var2.start();
                }
            }
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
            SnsMethodCalculate.markEndTimeMs("startCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
        }
        SnsMethodCalculate.markEndTimeMs("startCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewHelper");
    }

    public void b(e eVar) {
        SnsMethodCalculate.markStartTimeMs("stopCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewHelper");
        if (eVar != null) {
            c cVar = (c) eVar;
            SnsMethodCalculate.markStartTimeMs("stopCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
            t4 t4Var = cVar.f314828a;
            t4Var.getClass();
            SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
            s4 s4Var = t4Var.f313857d;
            if (s4Var != null) {
                s4Var.cancel();
                t4Var.f313857d = null;
            }
            t4Var.f313858e = null;
            SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.helper.CountDownTimer");
            SnsMethodCalculate.markEndTimeMs("stopCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
            SnsMethodCalculate.markStartTimeMs("setCountDownView", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
            cVar.f314830c = null;
            SnsMethodCalculate.markEndTimeMs("setCountDownView", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewModel");
        }
        SnsMethodCalculate.markEndTimeMs("stopCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownViewHelper");
    }
}

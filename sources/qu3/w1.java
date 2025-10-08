package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q84 f340395e;

    public w1(String str, q84 q84Var) {
        this.f340394d = str;
        this.f340395e = q84Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q84 q84Var = this.f340395e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$7");
        try {
            m2.j("TimeLineAdPreloadHelper", "startPreloadBigImage, snsId=" + this.f340394d + ", mediaId=" + q84Var.f408099d, null);
            pw3.q0 q0Var = new pw3.q0(q84Var);
            q0Var.d(3);
            q0Var.e(q84Var.f408099d);
            l4.Zb().d(q84Var, q84Var.f408100e == 6 ? 5 : 1, q0Var, w6.f183865k);
        } catch (Throwable th6) {
            m2.e("TimeLineAdPreloadHelper", "startPreloadBigImage exp=" + th6.toString(), null);
            pw3.p.c("TimeLineAdPreloadHelper, startPreloadBigImage", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$7");
    }
}

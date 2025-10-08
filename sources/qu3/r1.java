package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q84 f340375e;

    public r1(String str, q84 q84Var) {
        this.f340374d = str;
        this.f340375e = q84Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q84 q84Var = this.f340375e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$2");
        try {
            m2.j("TimeLineAdPreloadHelper", "startPreloadThumb, snsId=" + this.f340374d + ", mediaId=" + q84Var.f408099d, null);
            pw3.q0 q0Var = new pw3.q0(q84Var);
            q0Var.d(1);
            q0Var.e(q84Var.f408099d);
            l4.Zb().d(q84Var, q84Var.f408100e == 6 ? 5 : 1, q0Var, w6.f183865k);
        } catch (Throwable th6) {
            m2.e("TimeLineAdPreloadHelper", "startPreloadThumb exp=" + th6.toString(), null);
            pw3.p.c("TimeLineAdPreloadHelper, startPreloadThumb", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$2");
    }
}

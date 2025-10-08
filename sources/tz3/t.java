package tz3;

import aw0.b3;
import aw0.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import wq4.q84;

/* loaded from: classes4.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f368402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f368403e;

    public t(q84 q84Var, String str) {
        this.f368402d = q84Var;
        this.f368403e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$Companion$getMediaDownloader$1");
        Iterator it = b3.n(this.f368402d.f408099d).iterator();
        while (it.hasNext()) {
            t2 t2Var = (t2) it.next();
            String str = t2Var.B;
            boolean z16 = false;
            if (str != null && wk5.n0.y(str, this.f368403e, false)) {
                z16 = true;
            }
            if (z16) {
                kk3.c0.f290904a.j(t2Var.C);
                b3.d(t2Var.d());
                m2.j("MicroMsg.FlexibleResourceHelper", "delete video info:" + t2Var, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$Companion$getMediaDownloader$1");
    }
}

package qu3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f340383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f340384e;

    public u0(SnsInfo snsInfo, List list, int i16) {
        this.f340383d = snsInfo;
        this.f340384e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v0 v0Var;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$preload$1");
        SnsInfo snsInfo = this.f340383d;
        List list = this.f340384e;
        try {
            v0Var = v0.f340388a;
        } catch (Throwable th6) {
            pw3.p.c("AdWeappPreRenderHelper", th6);
        }
        if (v0.a(v0Var)) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$preload$1");
        } else {
            v0.b(v0Var, snsInfo, list, 1045);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$preload$1");
        }
    }
}

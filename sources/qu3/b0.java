package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f340250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w6 f340251e;

    public b0(q84 q84Var, w6 w6Var) {
        this.f340250d = q84Var;
        this.f340251e = w6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$2");
        l4.Zb().d(this.f340250d, 4, null, this.f340251e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$2");
    }
}

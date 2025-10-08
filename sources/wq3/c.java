package wq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f394303d;

    public c(d dVar) {
        this.f394303d = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene$startAnim$1");
        MMPAGView mMPAGViewC = d.c(this.f394303d);
        if (mMPAGViewC != null) {
            mMPAGViewC.g();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene$startAnim$1");
    }
}

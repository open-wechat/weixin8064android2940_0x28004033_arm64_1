package vq3;

import com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsAdAnimProxyUI f385504d;

    public b(SnsAdAnimProxyUI snsAdAnimProxyUI) {
        this.f385504d = snsAdAnimProxyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$1");
        SnsAdAnimProxyUI snsAdAnimProxyUI = this.f385504d;
        if (!snsAdAnimProxyUI.isFinishing()) {
            snsAdAnimProxyUI.finish();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$1");
    }
}

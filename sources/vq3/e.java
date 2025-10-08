package vq3;

import com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsAdAnimProxyUI f385508d;

    public e(SnsAdAnimProxyUI snsAdAnimProxyUI) {
        this.f385508d = snsAdAnimProxyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$4");
        m2.s("SnsAdAnimProxyUI", "enable back", null);
        f fVar = SnsAdAnimProxyUI.f152878n;
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        this.f385508d.f152882h = true;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$4");
    }
}

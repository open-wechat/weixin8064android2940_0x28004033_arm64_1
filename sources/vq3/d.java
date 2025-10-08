package vq3;

import com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f385506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdAnimProxyUI f385507e;

    public d(SnsAdAnimProxyUI snsAdAnimProxyUI, int i16) {
        this.f385507e = snsAdAnimProxyUI;
        this.f385506d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$3");
        m2.e("SnsAdAnimProxyUI", "protectFinish run, maxLifeDuration=" + this.f385506d, null);
        SnsAdAnimProxyUI snsAdAnimProxyUI = this.f385507e;
        if (!snsAdAnimProxyUI.isFinishing()) {
            m2.e("SnsAdAnimProxyUI", "do protect finish activity", null);
            SnsAdAnimProxyUI.K6(13);
            snsAdAnimProxyUI.finish();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$3");
    }
}

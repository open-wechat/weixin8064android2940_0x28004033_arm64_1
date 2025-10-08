package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class k2 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f205790a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f205791b;

    public k2(String str, di5.p pVar) {
        this.f205790a = str;
        this.f205791b = pVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$download$1");
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.ScanQRCode", "the " + this.f205790a + " download completed, the path is " + str + '!', null);
        di5.p pVar = this.f205791b;
        if (str != null) {
            pVar.invoke(0, str);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            pVar.invoke(-1, "");
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$download$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$download$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$download$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$download$1");
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ScanQRCode", "the " + this.f205790a + " download failed!", null);
        this.f205791b.invoke(-1, "");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$download$1");
    }
}

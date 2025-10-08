package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mx3.e0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class w implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f306528a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f306529b;

    public w(String str, di5.p pVar) {
        this.f306528a = str;
        this.f306529b = pVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$download$1");
        f0 f0Var = null;
        m2.j("SnsAdForm.ScanQR", "the " + this.f306528a + " download completed, the path is " + str + '!', null);
        di5.p pVar = this.f306529b;
        if (str != null) {
            pVar.invoke(0, str);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            pVar.invoke(-1, "");
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$download$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$download$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$download$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$download$1");
        m2.e("SnsAdForm.ScanQR", "the " + this.f306528a + " download failed!", null);
        this.f306529b.invoke(-1, "");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$download$1");
    }
}

package ms3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class v implements pw3.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f306526a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ls3.d f306527b;

    public v(x xVar, ls3.d dVar) {
        this.f306526a = xVar;
        this.f306527b = dVar;
    }

    @Override // pw3.z
    public final void a(String str, boolean z16, String str2, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$doScan$2");
        x.b(this.f306526a, this.f306527b, z16);
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$doScan$2");
    }
}

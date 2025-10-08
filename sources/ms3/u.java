package ms3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u implements pw3.z {

    /* renamed from: a */
    public final /* synthetic */ x f306524a;

    /* renamed from: b */
    public final /* synthetic */ ls3.d f306525b;

    public u(x xVar, ls3.d dVar) {
        this.f306524a = xVar;
        this.f306525b = dVar;
    }

    @Override // pw3.z
    public final void a(String str, boolean z16, String str2, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$doScan$1");
        x.b(this.f306524a, this.f306525b, z16);
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR$doScan$1");
    }
}

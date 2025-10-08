package q90;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k implements pw3.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r90.u3 f333779a;

    public k(l lVar, r90.u3 u3Var) {
        this.f333779a = u3Var;
    }

    @Override // pw3.z
    public void a(String str, boolean z16, String str2, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.feature.sns.AdQRScanService$1");
        try {
            r90.u3 u3Var = this.f333779a;
            if (u3Var != null) {
                ((vh4.d0) u3Var).a(str, z16, str2, bundle);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.feature.sns.AdQRScanService$1");
    }
}

package pw3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class g0 implements t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f331471a;

    public g0(h0 h0Var) {
        this.f331471a = h0Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil$2$1");
        m2.j("SnsAdUtil", "onLaunchApp=" + z16 + ", launchCancel=" + z17, null);
        h0 h0Var = this.f331471a;
        if (z16) {
            if (h0Var.f331478f != 2) {
                b0.e(h0Var.f331479g, h0Var.f331480h, 1, 2, h0Var.f331481i, h0Var.f331482m, h0Var.f331483n);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 83);
        }
        if (!z16) {
            ka.e(h0Var.f331476d);
        }
        SnsMethodCalculate.markEndTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil$2$1");
    }
}

package pw3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class e0 implements t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f331429a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f331430b;

    public e0(f0 f0Var, c cVar) {
        this.f331430b = f0Var;
        this.f331429a = cVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil$1$1");
        m2.j("SnsAdUtil", "appPageUrl!=null, onLaunchApp=" + z16 + ", launchCancel=" + z17, null);
        f0 f0Var = this.f331430b;
        if (z16) {
            int i16 = f0Var.f331461h;
            c cVar = this.f331429a;
            if (i16 != 2) {
                b0.e(f0Var.f331462i, f0Var.f331463m, 1, 2, f0Var.f331457d, f0Var.f331459f, f0Var.f331460g);
                nr3.z.i(cVar);
            }
            ArrayList arrayList = nr3.z.f313933a;
            SnsMethodCalculate.markStartTimeMs("reportDeepLinkComplete", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            try {
                e eVar = new e();
                eVar.m(4002011);
                eVar.o(cVar.f331387a);
                eVar.f(cVar.f331388b);
                eVar.l(cVar.f331389c);
                eVar.c(cVar.f331390d);
                eVar.p(cVar.f331392f);
                eVar.n(cVar.f331393g);
                eVar.q(cVar.f331394h);
                eVar.h(cVar.f331397k);
                eVar.j(cVar.f331399m);
                eVar.i(1);
                bv3.t0.a(eVar.a());
            } catch (Throwable th6) {
                m2.e("AdConversionOnlineReportHelper", "reportDeepLinkComplete, exp is " + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("reportDeepLinkComplete", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 80);
        }
        if (!z16) {
            ka.e(f0Var.f331464n);
        }
        SnsMethodCalculate.markEndTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil$1$1");
    }
}

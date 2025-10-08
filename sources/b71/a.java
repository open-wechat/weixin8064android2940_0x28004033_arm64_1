package b71;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.re;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f12841d;

    public a(d dVar) {
        this.f12841d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandInitConfigWC appBrandInitConfigWC;
        d dVar = this.f12841d;
        k6 k6VarI0 = dVar.f12845e.f12846a.I0();
        k91.b bVar = k91.b.f287802f;
        if (k6VarI0 == null || (appBrandInitConfigWC = dVar.f12844d) == null) {
            m2.e("MicroMsg.AppBrand.RuntimeRestartHelper", "restart skip with Null runtime", null);
        } else {
            k6VarI0.g1(new re(k6VarI0, bVar, appBrandInitConfigWC));
        }
    }
}

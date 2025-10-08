package b71;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.o0;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e implements o0 {

    /* renamed from: a */
    public final /* synthetic */ c0 f12846a;

    /* renamed from: b */
    public final /* synthetic */ int f12847b;

    /* renamed from: c */
    public final /* synthetic */ f f12848c;

    public e(f fVar, c0 c0Var, int i16) {
        this.f12848c = fVar;
        this.f12846a = c0Var;
        this.f12847b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.o0
    public void a(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        if (appBrandInitConfigWC == null) {
            this.f12846a.a(this.f12847b, this.f12848c.o("fail sync error"));
        } else if (this.f12846a.I0() == null || this.f12846a.I0().R || this.f12846a.I0().q0()) {
            m2.e("MicroMsg.AppBrand.JsApiUpdateApp", "onResult with newConfig(%s %d %d) but runtime destroyed", appBrandInitConfigWC.f72848d, Integer.valueOf(appBrandInitConfigWC.f72851g), Integer.valueOf(appBrandInitConfigWC.L));
        } else {
            this.f12846a.p(new d(this, appBrandInitConfigWC));
        }
    }
}

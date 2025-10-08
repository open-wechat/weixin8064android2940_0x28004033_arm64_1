package h81;

import af.q;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a extends v0 {

    /* renamed from: d */
    public final /* synthetic */ f f259776d;

    public a(f fVar) {
        this.f259776d = fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void b() {
        super.b();
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onCreate", null);
        this.f259776d.f259784g = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onDestroy", null);
        f fVar = this.f259776d;
        fVar.b();
        x0.e(fVar.f259782e, this);
        fVar.f259786i.clear();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        super.e(w0Var);
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onPause, type: " + w0Var, null);
        this.f259776d.t(w0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        super.g();
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onResume", null);
        f fVar = this.f259776d;
        fVar.f259784g = false;
        if (fVar.f259797w.getAndSet(false)) {
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onRuntimeForeground, ignore", null);
            return;
        }
        q qVarG = fVar.g();
        if (qVarG == null) {
            return;
        }
        if (fVar.l()) {
            fVar.A(qVarG);
        }
        fVar.f259787m = false;
        fVar.f259783f.a();
        fVar.f259788n = null;
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onRuntimeForeground, disableAppBrandBackgroundRun", null);
        fVar.b();
    }
}

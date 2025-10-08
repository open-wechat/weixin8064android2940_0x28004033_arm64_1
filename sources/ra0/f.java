package ra0;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class f extends v0 {

    /* renamed from: d */
    public final /* synthetic */ i f343680d;

    public f(i iVar) {
        this.f343680d = iVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j("MicroMsg.TingAudioRecorder", "AppBrandLifeCycle onDestroy", null);
        i iVar = this.f343680d;
        x0.e(iVar.f343688f, iVar.f343690h);
        iVar.f343690h = null;
        y71.h hVar = iVar.f343689g;
        if (hVar != null) {
            m2.j("MicroMsg.DefaultLuggageRecorder", "onDestroy", null);
            ((y71.d) hVar).release();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        m2.j("MicroMsg.TingAudioRecorder", "AppBrandLifeCycle onPause", null);
        if (this.f343680d.f343689g != null) {
            m2.j("MicroMsg.DefaultLuggageRecorder", "onBackground", null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        m2.j("MicroMsg.TingAudioRecorder", "AppBrandLifeCycle onResume", null);
        if (this.f343680d.f343689g != null) {
            m2.j("MicroMsg.DefaultLuggageRecorder", "onForeground", null);
        }
    }
}

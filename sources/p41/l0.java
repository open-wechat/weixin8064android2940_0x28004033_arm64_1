package p41;

import cb1.w0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class l0 implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f324163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f324164b;

    public l0(m0 m0Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f324163a = m0Var;
        this.f324164b = tVar;
    }

    @Override // p41.z
    public void a() {
        m2.j("MicroMsg.JsApiInsertCameraWC", "onInit", null);
        m0 m0Var = this.f324163a;
        if (m0Var.f324165i == null) {
            com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f324164b;
            if (tVar instanceof p5) {
                m0Var.f324165i = cb1.c.a(((p5) tVar).getRuntime()).i(cb1.d.CAMERA);
            }
        }
    }

    @Override // p41.z
    public void b() {
        m2.j("MicroMsg.JsApiInsertCameraWC", "onRelease", null);
        m0 m0Var = this.f324163a;
        w0 w0Var = m0Var.f324165i;
        if (w0Var != null) {
            kotlin.jvm.internal.o.d(w0Var);
            w0Var.dismiss();
            m0Var.f324165i = null;
        }
    }
}

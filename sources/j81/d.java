package j81;

import cb1.w0;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import p41.z;

/* loaded from: classes8.dex */
public class d implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f278508a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f278509b;

    public d(g gVar, t tVar) {
        this.f278509b = gVar;
        this.f278508a = tVar;
    }

    @Override // p41.z
    public void a() {
        m2.j("MicroMsg.JsApiInsertXWebCamera", "onInit", null);
        g gVar = this.f278509b;
        if (gVar.f278515h == null) {
            t tVar = this.f278508a;
            if (tVar instanceof p5) {
                gVar.f278515h = cb1.c.a(((p5) tVar).getRuntime()).i(cb1.d.CAMERA);
            }
        }
    }

    @Override // p41.z
    public void b() {
        m2.j("MicroMsg.JsApiInsertXWebCamera", "onRelease", null);
        g gVar = this.f278509b;
        w0 w0Var = gVar.f278515h;
        if (w0Var != null) {
            w0Var.dismiss();
            gVar.f278515h = null;
        }
    }
}

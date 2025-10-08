package j61;

import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p5 f277490d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277491e;

    /* renamed from: f */
    public final /* synthetic */ int f277492f;

    /* renamed from: g */
    public final /* synthetic */ f f277493g;

    public e(p5 p5Var, com.tencent.mm.plugin.appbrand.y yVar, int i16, f fVar) {
        this.f277490d = p5Var;
        this.f277491e = yVar;
        this.f277492f = i16;
        this.f277493g = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p5 p5Var = this.f277490d;
        if (p5Var.H == null) {
            com.tencent.mm.plugin.appbrand.page.o oVar = p5Var.N;
            if (oVar != null) {
                oVar.f81831b = true;
            }
        } else {
            p5Var.i1();
        }
        com.tencent.mm.plugin.appbrand.y yVar = this.f277491e;
        kotlin.jvm.internal.o.d(yVar);
        yVar.a(this.f277492f, this.f277493g.o("ok"));
    }
}

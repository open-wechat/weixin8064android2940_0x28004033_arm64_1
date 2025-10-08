package c81;

import com.tencent.mm.plugin.webview.core.d3;

/* loaded from: classes6.dex */
public final class f0 extends d3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0 f20688b;

    public f0(v0 v0Var) {
        this.f20688b = v0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void m() {
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f20688b.S1;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        t1 t1Var = oVar instanceof t1 ? (t1) oVar : null;
        if (t1Var != null) {
            r1 r1Var = (r1) t1Var;
            r1Var.runOnUiThread(new i1(r1Var));
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void n() {
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f20688b.S1;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        t1 t1Var = oVar instanceof t1 ? (t1) oVar : null;
        if (t1Var != null) {
            r1 r1Var = (r1) t1Var;
            r1Var.runOnUiThread(new j1(r1Var));
        }
    }
}

package bf;

import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes8.dex */
public final class d1 implements com.tencent.mm.plugin.appbrand.jsapi.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f14898d;

    public d1(o1 o1Var) {
        this.f14898d = o1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public final void b() {
        o1 o1Var = this.f14898d;
        o1Var.f14965q = true;
        o0 o0VarQ = o1Var.q();
        e4 e4Var = o0VarQ.f14948h;
        if (e4Var.e()) {
            return;
        }
        e4Var.d();
        o0VarQ.f14947g = true;
    }
}

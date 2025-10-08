package bf;

import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes8.dex */
public final class e1 implements com.tencent.mm.plugin.appbrand.jsapi.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f14904d;

    public e1(o1 o1Var) {
        this.f14904d = o1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public final void c() {
        o1 o1Var = this.f14904d;
        o1Var.f14965q = false;
        o0 o0VarQ = o1Var.q();
        e4 e4Var = o0VarQ.f14948h;
        if (e4Var.e()) {
            o0VarQ.f14947g = false;
            e4Var.c(5000L, 5000L);
        }
    }
}

package wm1;

import com.tencent.mm.app.l2;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes7.dex */
public final class m implements l2 {

    /* renamed from: d */
    public final /* synthetic */ n f393560d;

    public m(n nVar) {
        this.f393560d = nVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("MicroMsg.PluginCast", "onAppBackground " + this.f393560d.da(), null);
        u0 u0Var = t0.f344539d;
        k kVar = new k(this.f393560d);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(kVar, 2000L, false);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        m2.j("MicroMsg.PluginCast", "onAppForeground " + this.f393560d.da(), null);
        u0 u0Var = t0.f344539d;
        l lVar = new l(this.f393560d);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(lVar, 2000L, false);
    }
}

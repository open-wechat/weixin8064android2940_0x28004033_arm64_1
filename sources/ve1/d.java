package ve1;

import com.tencent.mm.plugin.appbrand.o9;
import com.tencent.mm.sdk.platformtools.x8;
import fk.j1;
import fk.k1;
import fk.k3;

/* loaded from: classes8.dex */
public class d implements j1 {

    /* renamed from: a */
    public final /* synthetic */ Boolean f381243a;

    /* renamed from: b */
    public final /* synthetic */ e f381244b;

    public d(e eVar, Boolean bool) {
        this.f381244b = eVar;
        this.f381243a = bool;
    }

    @Override // fk.j1
    public void a(String str, k1 k1Var) {
        e eVar;
        k3 k3Var;
        if (!this.f381243a.booleanValue() || (k3Var = (eVar = this.f381244b).f381248d) == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        ((o9) k3Var).a(System.currentTimeMillis() - eVar.f381245a);
    }
}

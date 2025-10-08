package kv1;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.ga;
import wq4.mi3;

/* loaded from: classes14.dex */
public class g implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f294241d;

    public g(h hVar, c0 c0Var) {
        this.f294241d = c0Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        boolean z16;
        boolean z17;
        if (n1Var.getType() != 1926) {
            return 0;
        }
        if (i16 == 0 && i17 == 0) {
            mi3 mi3Var = (mi3) oVar.f66621b.f66604a;
            z17 = true;
            z16 = mi3Var != null && mi3Var.f404919d;
        } else {
            z16 = false;
            z17 = false;
        }
        c0 c0Var = this.f294241d;
        if (c0Var != null) {
            ((ga) c0Var).a(z17, z16);
        }
        return 0;
    }
}

package c50;

import bv4.n0;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import java.util.List;
import rd5.t0;

/* loaded from: classes10.dex */
public final class s implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        d63.k kVar;
        List list = d63.k.f208405d;
        synchronized (d63.k.class) {
            kVar = (d63.k) n0.c(d63.k.class);
        }
        kVar.getClass();
        if (str == null || !str.startsWith("autoauth_errmsg_")) {
            ((t0) t0.f344539d).h(new d63.i(kVar, n1Var, i16, i17), "NetworkOptReport");
        }
    }
}

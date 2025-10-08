package xc1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rg0.j1;
import rg0.l;
import rj.v;

/* loaded from: classes6.dex */
public final class c {
    public c(i iVar) {
    }

    public final boolean a() {
        e0 e0Var = (e0) n0.c(e0.class);
        d0 d0Var = d0.clicfg_android_appbrand_fakenative_use_snapshot_loading;
        String str = z.f182616a;
        return ((oy1.e) e0Var).Na(d0Var, false);
    }

    public final String b(String str) {
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(vj0.b.e());
        sb7.append("appbrand/runtime_snapshots/");
        String string = new v(((vg0.c) j1.p().a()).a() ? j1.b().h() : l.d()).toString();
        o.f(string, "let(...)");
        sb7.append(string);
        String string2 = sb7.toString();
        w6.v(string2);
        sb6.append(string2);
        sb6.append('/');
        sb6.append(str);
        return sb6.toString();
    }
}

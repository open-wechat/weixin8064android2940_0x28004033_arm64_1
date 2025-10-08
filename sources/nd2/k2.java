package nd2;

import android.view.MenuItem;
import java.util.Map;
import qb2.nc;
import qb2.w6;

/* loaded from: classes.dex */
public final class k2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final k2 f310192d = new k2();

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        w6 w6Var = w6.f335063a;
        Map.Entry entry = (Map.Entry) ph5.n0.W(w6.f335066d.entrySet());
        if (entry == null) {
            return true;
        }
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var == null) {
            return true;
        }
        ld2.u.o(k0Var, null, null, new j2(k0Var, entry, null), 3, null);
        return true;
    }
}

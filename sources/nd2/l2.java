package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import qb2.nc;
import wq4.dp1;
import zd2.p6;

/* loaded from: classes.dex */
public final class l2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final l2 f310196d = new l2();

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        p6 p6Var;
        LiveMutableData liveMutableData;
        kotlin.jvm.internal.o.g(it, "it");
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (p6Var = (p6) k0Var.business(p6.class)) != null && (liveMutableData = p6Var.f444002f) != null) {
            dp1 dp1Var = new dp1();
            dp1Var.set(2, "\u9080\u8bf7\u597d\u53cb\u89c2\u770b\u76f4\u64ad");
            dp1Var.set(1, 7);
            liveMutableData.postValue(dp1Var);
        }
        return true;
    }
}

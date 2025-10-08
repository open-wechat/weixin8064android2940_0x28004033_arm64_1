package nd2;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import qb2.nc;
import wq4.dp1;

/* loaded from: classes.dex */
public final class q2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f310218d;

    public q2(x2 x2Var) {
        this.f310218d = x2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        y62.g gVar;
        androidx.lifecycle.j0 j0Var;
        kotlin.jvm.internal.o.g(it, "it");
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (gVar = (y62.g) liveRoomControllerStore.controller(y62.g.class)) != null && (j0Var = gVar.f430690p) != null) {
            dp1 dp1Var = new dp1();
            dp1Var.set(0, String.valueOf(System.currentTimeMillis()));
            dp1Var.set(1, 6);
            x2 x2Var = this.f310218d;
            dp1Var.set(2, x2Var.f310256a.getResources().getString(R.string.mn_));
            dp1Var.set(3, x2Var.f310256a.getResources().getString(R.string.mn9));
            j0Var.postValue(dp1Var);
        }
        return true;
    }
}

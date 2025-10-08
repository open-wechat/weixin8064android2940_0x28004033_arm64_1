package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import qb2.nc;
import wq4.uy1;
import y62.nk;

/* loaded from: classes.dex */
public final class u2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final u2 f310241d = new u2();

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        nk nkVar;
        androidx.lifecycle.j0 j0Var;
        kotlin.jvm.internal.o.g(it, "it");
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (nkVar = (nk) liveRoomControllerStore.controller(nk.class)) != null && (j0Var = nkVar.f431349w) != null) {
            uy1 uy1Var = new uy1();
            uy1Var.set(0, 5000);
            uy1Var.set(1, 3600000);
            j0Var.postValue(uy1Var);
        }
        return true;
    }
}

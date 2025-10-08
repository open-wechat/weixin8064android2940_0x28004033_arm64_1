package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import qb2.nc;
import wq4.ov1;
import wq4.rv1;
import y62.pr;

/* loaded from: classes.dex */
public final class v2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final v2 f310246d = new v2();

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        pr prVar;
        androidx.lifecycle.j0 j0Var;
        kotlin.jvm.internal.o.g(it, "it");
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (prVar = (pr) liveRoomControllerStore.controller(pr.class)) != null && (j0Var = prVar.f431495q) != null) {
            ov1 ov1Var = new ov1();
            ov1Var.set(0, Boolean.TRUE);
            ov1Var.set(3, 5000);
            ov1Var.set(2, 30000);
            rv1 rv1Var = new rv1();
            rv1Var.set(0, Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
            rv1Var.set(1, 1);
            rv1Var.set(4, "test");
            rv1Var.set(20, Integer.valueOf(rv1Var.getInteger(0) % 2 == 0 ? 1 : 0));
            ov1Var.set(1, rv1Var);
            j0Var.postValue(ov1Var);
        }
        return true;
    }
}

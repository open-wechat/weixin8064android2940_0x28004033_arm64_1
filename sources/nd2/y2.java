package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import qb2.nc;
import wq4.wr4;
import y62.lm;

/* loaded from: classes.dex */
public final class y2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f310261d;

    public y2(g3 g3Var) {
        this.f310261d = g3Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        lm lmVar;
        androidx.lifecycle.j0 j0Var;
        kotlin.jvm.internal.o.g(it, "it");
        wr4 wr4Var = new wr4();
        wr4Var.set(1, g3.a(this.f310261d));
        wr4Var.set(2, "\u80cc\u5305\u6536\u5230\u65b0\u793c\u7269\uff0c\u9001\u7ed9\u4e3b\u64ad\u5427");
        wr4Var.set(4, 1);
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (lmVar = (lm) liveRoomControllerStore.controller(lm.class)) != null && (j0Var = lmVar.f431196o) != null) {
            j0Var.postValue(wr4Var);
        }
        return true;
    }
}

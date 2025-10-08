package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.LinkedList;
import nt0.kc;
import qb2.nc;
import wq4.oj3;
import wq4.wr4;
import y62.lm;

/* loaded from: classes.dex */
public final class z2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f310266d;

    public z2(g3 g3Var) {
        this.f310266d = g3Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        lm lmVar;
        androidx.lifecycle.j0 j0Var;
        kotlin.jvm.internal.o.g(it, "it");
        wr4 wr4Var = new wr4();
        wr4Var.set(1, g3.a(this.f310266d));
        wr4Var.set(2, "\u80cc\u5305\u4e2d\u6709\u793c\u7269\u5373\u5c06\u5931\u6548\uff0c\u9001\u7ed9\u4e3b\u64ad\u5427");
        wr4Var.set(4, 2);
        LinkedList linkedList = new LinkedList();
        oj3 oj3Var = new oj3();
        oj3Var.set(2, Integer.valueOf(kc.e() + 172800));
        oj3Var.set(1, 1L);
        linkedList.add(oj3Var);
        wr4Var.set(3, linkedList);
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (lmVar = (lm) liveRoomControllerStore.controller(lm.class)) != null && (j0Var = lmVar.f431197p) != null) {
            j0Var.postValue(wr4Var);
        }
        return true;
    }
}

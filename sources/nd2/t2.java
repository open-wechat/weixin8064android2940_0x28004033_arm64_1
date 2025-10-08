package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import qb2.nc;
import wq4.i47;
import y62.nk;

/* loaded from: classes.dex */
public final class t2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final t2 f310235d = new t2();

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        nk nkVar;
        kotlin.jvm.internal.o.g(it, "it");
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore == null || (nkVar = (nk) liveRoomControllerStore.controller(nk.class)) == null) {
            return true;
        }
        nkVar.h4(i47.MMFinderLiveLikeSource_ForwardRealnameLikeButton, null);
        return true;
    }
}

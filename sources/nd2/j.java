package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.DiffMutableLiveData;
import java.util.LinkedList;
import nt0.kc;
import qb2.nc;
import wq4.mp3;
import wq4.rx3;
import y62.r7;

/* loaded from: classes3.dex */
public final class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final j f310182d = new j();

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        r7 r7Var;
        DiffMutableLiveData diffMutableLiveData;
        kotlin.jvm.internal.o.g(it, "it");
        rx3 rx3Var = new rx3();
        rx3Var.set(0, Integer.valueOf(kc.e()));
        rx3Var.set(1, Integer.valueOf(rx3Var.getInteger(0) + 35));
        LinkedList linkedList = new LinkedList();
        new mp3().set(0, "MMFinderLiveGift100001");
        rx3Var.set(2, linkedList);
        rx3Var.set(5, String.valueOf(kc.e()));
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (r7Var = (r7) liveRoomControllerStore.controller(r7.class)) != null && (diffMutableLiveData = r7Var.f431612x) != null) {
            diffMutableLiveData.postValue(rx3Var);
        }
        return true;
    }
}

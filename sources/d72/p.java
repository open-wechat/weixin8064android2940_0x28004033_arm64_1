package d72;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.kc;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f208539e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(LiveRoomControllerStore liveRoomControllerStore, ViewGroup viewGroup) {
        super(0);
        this.f208538d = liveRoomControllerStore;
        this.f208539e = viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup;
        LiveRoomControllerStore liveRoomControllerStore = this.f208538d;
        Iterator<T> it = liveRoomControllerStore.getControllers().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            viewGroup = this.f208539e;
            if (!zHasNext) {
                break;
            }
            LiveRoomController liveRoomController = (LiveRoomController) it.next();
            if (viewGroup instanceof kc) {
                b bVar = liveRoomController instanceof b ? (b) liveRoomController : null;
                if (bVar != null) {
                    bVar.f208501e = (kc) viewGroup;
                }
            }
            liveRoomController.onViewMount(viewGroup);
        }
        Iterator<T> it5 = liveRoomControllerStore.getControllers().iterator();
        while (it5.hasNext()) {
            ((LiveRoomController) it5.next()).afterViewMount(viewGroup);
        }
        return oh5.f0.f319900a;
    }
}

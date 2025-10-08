package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f208543d = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator<T> it = this.f208543d.getControllers().iterator();
        while (it.hasNext()) {
            ((LiveRoomController) it.next()).onLivePause();
        }
        return oh5.f0.f319900a;
    }
}

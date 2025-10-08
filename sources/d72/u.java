package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Iterator;
import wq4.v61;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v61 f208546e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(LiveRoomControllerStore liveRoomControllerStore, v61 v61Var) {
        super(0);
        this.f208545d = liveRoomControllerStore;
        this.f208546e = v61Var;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator<T> it = this.f208545d.getControllers().iterator();
        while (it.hasNext()) {
            ((LiveRoomController) it.next()).onLiveStart(this.f208546e);
        }
        return oh5.f0.f319900a;
    }
}

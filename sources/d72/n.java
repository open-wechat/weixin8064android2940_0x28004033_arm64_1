package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Iterator;
import wq4.g21;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g21 f208535e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(LiveRoomControllerStore liveRoomControllerStore, g21 g21Var) {
        super(0);
        this.f208534d = liveRoomControllerStore;
        this.f208535e = g21Var;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator<T> it = this.f208534d.getControllers().iterator();
        while (it.hasNext()) {
            ((LiveRoomController) it.next()).onLiveMsg(this.f208535e);
        }
        return oh5.f0.f319900a;
    }
}

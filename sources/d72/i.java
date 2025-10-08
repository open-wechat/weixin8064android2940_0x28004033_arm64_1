package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208527d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f208527d = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        for (Object obj : this.f208527d.getControllers()) {
            e eVar = obj instanceof e ? (e) obj : null;
            if (eVar != null) {
                eVar.pause();
            }
        }
        return oh5.f0.f319900a;
    }
}

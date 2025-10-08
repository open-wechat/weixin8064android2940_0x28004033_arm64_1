package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208548d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f208549e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(LiveRoomControllerStore liveRoomControllerStore, di5.a aVar) {
        super(0);
        this.f208548d = liveRoomControllerStore;
        this.f208549e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        LiveRoomControllerStore liveRoomControllerStore = this.f208548d;
        di5.a aVar = this.f208549e;
        synchronized (liveRoomControllerStore) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}

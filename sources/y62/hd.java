package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class hd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ xd f430817d;

    /* renamed from: e */
    public final /* synthetic */ LiveRoomControllerStore f430818e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(xd xdVar, LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f430817d = xdVar;
        this.f430818e = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        return new gd(this.f430817d, this.f430818e);
    }
}

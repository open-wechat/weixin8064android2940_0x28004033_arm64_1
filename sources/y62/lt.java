package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class lt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ mt f431209d;

    /* renamed from: e */
    public final /* synthetic */ LiveRoomControllerStore f431210e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt(mt mtVar, LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f431209d = mtVar;
        this.f431210e = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        return new wb2.i(new kt(this.f431209d, this.f431210e));
    }
}

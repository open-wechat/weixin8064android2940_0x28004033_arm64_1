package md2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import qb2.nc;

/* loaded from: classes3.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x2 f304287d = new x2();

    public x2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        rc2.d2 d2Var;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (d2Var = (rc2.d2) liveRoomControllerStore.controller(rc2.d2.class)) != null) {
            d2Var.O3(null, null);
        }
        return oh5.f0.f319900a;
    }
}

package s62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import qb2.nc;
import rc2.d2;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qx1 f352187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(qx1 qx1Var) {
        super(0);
        this.f352187d = qx1Var;
    }

    @Override // di5.a
    public Object invoke() {
        d2 d2Var;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (d2Var = (d2) liveRoomControllerStore.controller(d2.class)) != null) {
            d2Var.O3(this.f352187d, Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}

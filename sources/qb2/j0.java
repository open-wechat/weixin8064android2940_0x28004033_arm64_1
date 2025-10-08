package qb2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final j0 f334494d = new j0();

    public j0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        y62.t7 t7Var;
        o82.d dVar;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (t7Var = (y62.t7) liveRoomControllerStore.controller(y62.t7.class)) != null && (dVar = t7Var.f431764m) != null) {
            dVar.postValue(null);
        }
        return oh5.f0.f319900a;
    }
}

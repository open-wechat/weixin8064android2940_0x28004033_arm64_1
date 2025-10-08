package qb2;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class eb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final eb f334308d = new eb();

    public eb() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_IF_CLOSE_LIVE", true);
            bundle.putBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_MANUAL", false);
            k0Var.statusChange(bVar, bundle);
        }
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            d72.y.f208552a.a(liveRoomControllerStore);
        }
        return oh5.f0.f319900a;
    }
}

package n72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import qb2.nc;
import wq4.v61;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class s extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final di5.a f309237m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f309237m = new q(this);
    }

    public static final boolean N3(s sVar) {
        boolean zP4 = ((v0) sVar.business(v0.class)).P4();
        boolean zR3 = ((x0) sVar.business(x0.class)).R3();
        boolean z16 = !zP4 && zR3;
        m2.j("FinderLiveAnchorScreenCastUnexpectedFixController", "#isNeedBlockCamera isLiveBefore=" + zP4 + " isScreenCastGameMode=" + zR3 + " isNeedBlock=" + z16, null);
        return z16;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        super.onLiveActivate();
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            di5.a l16 = this.f309237m;
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) v0Var.f221504t1).add(l16);
        }
        ld2.u.d(this, null, null, new r(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            di5.a l16 = this.f309237m;
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) v0Var.f221504t1).remove(l16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        if (((x0) business(x0.class)).R3()) {
            m2.j("FinderLiveAnchorScreenCastUnexpectedFixController", "#onLiveStart isScreenCastGameMode, stopPreview now", null);
            nc ncVar = nc.f334681a;
            ei0.v0 v0Var = nc.f334685c;
            if (v0Var != null) {
                v0Var.C0();
            }
        }
    }
}

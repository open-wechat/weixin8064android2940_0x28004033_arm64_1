package l82;

import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import mx2.i;
import oh5.g;
import oh5.h;
import oh5.n;
import wq4.v61;

/* loaded from: classes6.dex */
public final class c extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final g f296594m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LiveRoomControllerStore store) {
        super(store);
        o.g(store, "store");
        this.f296594m = h.a(new b(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        m2.j("MicroMsg.LiveHandOffController", "onLiveDeactivate " + ((Number) ((n) this.f296594m).getValue()).longValue(), null);
        a aVar = a.f296591a;
        HandOff handOffC = aVar.c(getStore().getLiveRoomData());
        if (handOffC != null) {
            m2.j("MicroMsg.FinderLiveHandOffUtil", "delHandOff " + handOffC, null);
            ((i) n0.c(i.class)).O7(handOffC.getKey());
        }
        aVar.b(null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        m2.j("MicroMsg.LiveHandOffController", "onLiveStart " + ((Number) ((n) this.f296594m).getValue()).longValue(), null);
        a aVar = a.f296591a;
        HandOff handOffC = aVar.c(getStore().getLiveRoomData());
        if (handOffC != null) {
            aVar.b(handOffC);
            HandOff handOff = a.f296592b;
            if (o.b(handOff != null ? handOff.getKey() : null, handOffC.getKey())) {
                return;
            }
            m2.j("MicroMsg.FinderLiveHandOffUtil", "addOrUpdateHandOff " + handOffC, null);
            a.f296592b = handOffC;
            String key = handOffC.getKey();
            m2.j("MicroMsg.FinderLiveHandOffUtil", "save currentHandOffKey " + key, null);
            if (key != null) {
                r4.G().putString("FinderLiveHandOffUtil_current", key);
            } else {
                r4.G().remove("FinderLiveHandOffUtil_current");
            }
            ((i) n0.c(i.class)).qb(handOffC);
        }
    }
}

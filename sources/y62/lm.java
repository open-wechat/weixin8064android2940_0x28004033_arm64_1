package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.r42;
import wq4.s42;
import wq4.v61;

/* loaded from: classes.dex */
public final class lm extends d72.b implements d72.e {

    /* renamed from: m */
    public final String f431194m;

    /* renamed from: n */
    public com.tencent.mm.protobuf.g f431195n;

    /* renamed from: o */
    public final androidx.lifecycle.j0 f431196o;

    /* renamed from: p */
    public final androidx.lifecycle.j0 f431197p;

    /* renamed from: q */
    public Long f431198q;

    /* renamed from: r */
    public Long f431199r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431194m = "LivePkgGiftBubbleGuideController";
        this.f431196o = new androidx.lifecycle.j0();
        this.f431197p = new androidx.lifecycle.j0();
    }

    public final void N3() {
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.p9 p9Var = qb2.nc.f334695h;
        p9Var.f(26);
        r42 r42Var = new r42();
        r42Var.set(0, this.f431195n);
        p9Var.e(26, r42Var, new km(this, s42.class), true);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.f(26);
        this.f431195n = null;
        this.f431198q = null;
        this.f431199r = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        N3();
    }
}

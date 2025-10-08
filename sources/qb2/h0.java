package qb2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.wo1;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ wo1 f334420d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(wo1 wo1Var) {
        super(0);
        this.f334420d = wo1Var;
    }

    @Override // di5.a
    public Object invoke() {
        y62.t7 t7Var;
        o82.d dVar;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (t7Var = (y62.t7) liveRoomControllerStore.controller(y62.t7.class)) != null && (dVar = t7Var.f431764m) != null) {
            dVar.postValue(this.f334420d);
        }
        return oh5.f0.f319900a;
    }
}

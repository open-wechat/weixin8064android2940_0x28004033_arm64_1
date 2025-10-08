package fe2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228303d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(l5 l5Var) {
        super(0);
        this.f228303d = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        l5 l5Var = this.f228303d;
        td2.c cVar = l5Var.f389183c;
        if (cVar != null && (data = cVar.getData()) != null && (liveRoomControllerStore = data.f422692f) != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.g(liveRoomControllerStore));
        }
        ka2.w wVar = l5Var.F0;
        if (wVar != null) {
            wVar.C1();
        }
        return oh5.f0.f319900a;
    }
}

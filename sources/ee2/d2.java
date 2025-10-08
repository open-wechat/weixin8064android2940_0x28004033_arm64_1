package ee2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220607d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(r2 r2Var) {
        super(0);
        this.f220607d = r2Var;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        r2 r2Var = this.f220607d;
        td2.b bVar = r2Var.f389178c;
        if (bVar != null && (data = bVar.getData()) != null && (liveRoomControllerStore = data.f422692f) != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.g(liveRoomControllerStore));
        }
        ka2.w wVar = r2Var.f220693h0;
        if (wVar != null) {
            wVar.C1();
        }
        return oh5.f0.f319900a;
    }
}

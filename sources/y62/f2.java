package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class f2 implements ei0.w0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f430594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f430595e;

    public f2(LiveRoomControllerStore liveRoomControllerStore, g2 g2Var) {
        this.f430594d = liveRoomControllerStore;
        this.f430595e = g2Var;
    }

    @Override // ei0.w0
    public void E0(int i16, int i17, String str) throws JSONException {
        LiveRoomControllerStore liveRoomControllerStore = this.f430594d;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y yVar = d72.y.f208552a;
        yVar.i(liveRoomControllerStore, new j2(liveRoomControllerStore, i16, i17, str));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCommonController", "onSwitchRole currentRole: " + i16 + " errMsg: " + str, null);
        g2 g2Var = this.f430595e;
        if (i16 != 20) {
            g2.N3(g2Var);
            g2.S3(g2Var, 0, 0, 3, null);
            return;
        }
        g2Var.T3();
        g2Var.getClass();
        if (md2.k4.f304092a.B1() || g2Var.f430698q) {
            return;
        }
        g2Var.f430698q = true;
        LiveRoomControllerStore store = g2Var.getStore();
        kotlin.jvm.internal.o.g(store, "<this>");
        yVar.i(store, new h72.d(store));
        qb2.nc.f334681a.S(false);
    }

    @Override // ei0.w0
    public void a(int i16) throws JSONException {
        LiveRoomControllerStore liveRoomControllerStore = this.f430594d;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new i2(liveRoomControllerStore, i16));
        g2 g2Var = this.f430595e;
        g2.S3(g2Var, 0, 0, 3, null);
        g2.N3(g2Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCommonController", "onExitRoom " + i16, null);
    }

    @Override // ei0.w0
    public void e(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCommonController", "onEnterRoom " + j16, null);
        LiveRoomControllerStore liveRoomControllerStore = this.f430594d;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new h2(liveRoomControllerStore, j16));
    }
}

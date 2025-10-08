package r82;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.trtc.TRTCCloud;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f343219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(o2 o2Var, LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f343218d = o2Var;
        this.f343219e = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        TRTCCloud tRTCCloudR;
        ei0.v0 v0VarD3 = this.f343218d.D3();
        if (v0VarD3 == null || (tRTCCloudR = v0VarD3.R()) == null) {
            return null;
        }
        o2 o2Var = this.f343218d;
        LiveRoomControllerStore liveRoomControllerStore = this.f343219e;
        return new s82.v(liveRoomControllerStore, liveRoomControllerStore.getLiveRoomData(), tRTCCloudR, liveRoomControllerStore.getLiveRoomData().f363005i, o2Var);
    }
}

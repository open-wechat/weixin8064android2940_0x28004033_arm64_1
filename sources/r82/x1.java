package r82;

import java.util.LinkedList;
import qb2.nc;
import qb2.y8;
import wq4.o42;

/* loaded from: classes3.dex */
public final class x1 extends y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o2 f343338b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(o2 o2Var, Class cls) {
        super(cls);
        this.f343338b = o2Var;
    }

    @Override // qb2.y8
    public void a(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "startKTVSync: onPollingFail, =" + errMsg + " ret: " + i16, null);
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        o42 result = (o42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "onPollingSuccess first_song_version: " + result.f406255d + " song_list_version: " + result.f406256e + " self_wait_song_size: " + result.f406259h + " stay_trtc_room_time_after_stop_singing: " + result.f406260i + " all_wait_song_size: " + result.f406261m, null);
        o2 o2Var = this.f343338b;
        if (o2Var.e4().f2620u < result.f406255d) {
            ae2.g gVarE4 = o2Var.e4();
            LinkedList song_info_list = result.f406257f;
            kotlin.jvm.internal.o.f(song_info_list, "song_info_list");
            gVarE4.J3("syncRequest", song_info_list, result.f406255d);
        }
        if (o2Var.e4().f2621v < result.f406256e) {
            o2Var.e4().L3("syncRequest", result.f406258g);
            o2Var.e4().K3("syncRequest", result.f406256e);
        }
        o2Var.e4().I3(result.f406260i);
        o2Var.e4().f2622w = result.f406259h;
        o2Var.e4().f2623x = result.f406261m;
        nc.f334695h.h(37, o2Var.U3());
    }
}

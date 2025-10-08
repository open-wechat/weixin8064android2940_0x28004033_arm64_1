package qw2;

import android.os.Parcelable;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload;
import i51.d$$a;
import java.util.HashMap;
import nt0.kc;

/* loaded from: classes8.dex */
public final class c0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ m1 f340581d;

    public c0(m1 m1Var) {
        this.f340581d = m1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Parcelable parcelable = ((GameLiveCommonService$IPCLiveControlData) obj).f63188g;
        kotlin.jvm.internal.o.e(parcelable, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService.LiveCurrentRoomInfoPayload");
        GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload gameLiveAppbrandEventService$LiveCurrentRoomInfoPayload = (GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload) parcelable;
        m1 m1Var = this.f340581d;
        if (m1Var != null) {
            d$$a d__a = (d$$a) m1Var;
            i51.d dVar = d__a.f266996a;
            dVar.getClass();
            HashMap map = new HashMap(1);
            map.put("startTime", Long.valueOf(((System.currentTimeMillis() - kc.b()) / 1000) + gameLiveAppbrandEventService$LiveCurrentRoomInfoPayload.f133567d));
            map.put("topic", gameLiveAppbrandEventService$LiveCurrentRoomInfoPayload.f133568e);
            d__a.f266997b.a(d__a.f266998c, dVar.r("ok", map));
        }
    }
}

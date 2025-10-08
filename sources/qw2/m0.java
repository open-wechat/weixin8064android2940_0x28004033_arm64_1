package qw2;

import android.os.Parcelable;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveTopicPayload;
import i51.d$$b;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class m0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ o1 f340627d;

    public m0(o1 o1Var) {
        this.f340627d = o1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Parcelable parcelable = ((GameLiveCommonService$IPCLiveControlData) obj).f63188g;
        kotlin.jvm.internal.o.e(parcelable, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService.LiveTopicPayload");
        GameLiveAppbrandEventService$LiveTopicPayload gameLiveAppbrandEventService$LiveTopicPayload = (GameLiveAppbrandEventService$LiveTopicPayload) parcelable;
        o1 o1Var = this.f340627d;
        if (o1Var != null) {
            Boolean boolValueOf = Boolean.valueOf(gameLiveAppbrandEventService$LiveTopicPayload.f133603e);
            d$$b d__b = (d$$b) o1Var;
            i51.d dVar = d__b.f266999a;
            dVar.getClass();
            HashMap map = new HashMap(1);
            boolean zBooleanValue = boolValueOf.booleanValue();
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = d__b.f267000b;
            int i16 = d__b.f267001c;
            if (zBooleanValue) {
                c0Var.a(i16, dVar.r("ok", map));
            } else {
                map.put("errMsg", gameLiveAppbrandEventService$LiveTopicPayload.f133604f);
                c0Var.a(i16, dVar.r("fail", map));
            }
        }
    }
}

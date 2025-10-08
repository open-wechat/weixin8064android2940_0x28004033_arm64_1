package jr2;

import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f283227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f283228e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(long j16, k0 k0Var) {
        super(0);
        this.f283227d = j16;
        this.f283228e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        y64.c cVar;
        y64.c cVar2;
        y64.c cVar3;
        HashMap map = new HashMap();
        map.put("event", "onPrepared");
        map.put("playerId", Long.valueOf(this.f283227d));
        k0 k0Var = this.f283228e;
        r0 r0Var = k0Var.f283175n;
        int videoHeight = 0;
        map.put("width", Integer.valueOf((r0Var == null || (cVar3 = r0Var.f432460c) == null) ? 0 : ((y64.f0) cVar3).getVideoWidth()));
        r0 r0Var2 = k0Var.f283175n;
        if (r0Var2 != null && (cVar2 = r0Var2.f432460c) != null) {
            videoHeight = ((y64.f0) cVar2).getVideoHeight();
        }
        map.put("height", Integer.valueOf(videoHeight));
        r0 r0Var3 = k0Var.f283175n;
        map.put("duration", Long.valueOf((r0Var3 == null || (cVar = r0Var3.f432460c) == null) ? 0L : ((y64.f0) cVar).getDurationMs()));
        EventChannel.EventSink eventSink = ((lr2.b) k0Var.f283169e).f299336h;
        if (eventSink != null) {
            eventSink.success(map);
        }
        return oh5.f0.f319900a;
    }
}

package jr2;

import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ long f283222d;

    /* renamed from: e */
    public final /* synthetic */ k0 f283223e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j16, k0 k0Var) {
        super(0);
        this.f283222d = j16;
        this.f283223e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = new HashMap();
        map.put("event", "onFirstFrameRendered");
        map.put("playerId", Long.valueOf(this.f283222d));
        EventChannel.EventSink eventSink = ((lr2.b) this.f283223e.f283169e).f299336h;
        if (eventSink != null) {
            eventSink.success(map);
        }
        return oh5.f0.f319900a;
    }
}

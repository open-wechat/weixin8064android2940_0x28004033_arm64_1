package jr2;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k0 f283142d;

    /* renamed from: e */
    public final /* synthetic */ int f283143e;

    /* renamed from: f */
    public final /* synthetic */ int f283144f;

    /* renamed from: g */
    public final /* synthetic */ long f283145g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(k0 k0Var, int i16, int i17, long j16) {
        super(0);
        this.f283142d = k0Var;
        this.f283143e = i16;
        this.f283144f = i17;
        this.f283145g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f283142d;
        String str = k0Var.f283171g;
        StringBuilder sb6 = new StringBuilder("setOnStateChangeListener ");
        int i16 = this.f283143e;
        sb6.append(i16);
        sb6.append(' ');
        int i17 = this.f283144f;
        sb6.append(i17);
        m2.j(str, sb6.toString(), null);
        HashMap map = new HashMap();
        map.put("event", "onStateChange");
        map.put("playerId", Long.valueOf(this.f283145g));
        map.put("lastState", Integer.valueOf(i16));
        map.put("currentState", Integer.valueOf(i17));
        EventChannel.EventSink eventSink = ((lr2.b) k0Var.f283169e).f299336h;
        if (eventSink != null) {
            eventSink.success(map);
        }
        return oh5.f0.f319900a;
    }
}

package jr2;

import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f283160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f283161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f283162f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r64.a f283163g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(long j16, long j17, k0 k0Var, r64.a aVar) {
        super(0);
        this.f283160d = j16;
        this.f283161e = j17;
        this.f283162f = k0Var;
        this.f283163g = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        ir2.f fVar;
        y64.h hVar;
        HashMap map = new HashMap();
        map.put("event", "onProgress");
        map.put("playerId", Long.valueOf(this.f283160d));
        map.put("progress", Long.valueOf(this.f283161e));
        k0 k0Var = this.f283162f;
        EventChannel.EventSink eventSink = ((lr2.b) k0Var.f283169e).f299336h;
        if (eventSink != null) {
            eventSink.success(map);
        }
        r0 r0Var = k0Var.f283175n;
        r64.a aVar = this.f283163g;
        if (r0Var == null || (hVar = r0Var.f432463f) == null || (str = hVar.f432426d) == null) {
            str = aVar != null ? aVar.f342883s : null;
        }
        String str2 = str;
        if (str2 != null && (fVar = k0Var.f283170f) != null) {
            fVar.A(str2, this.f283160d, this.f283161e, aVar != null ? aVar.f342871g : 0L);
        }
        return oh5.f0.f319900a;
    }
}

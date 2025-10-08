package kf1;

import io.flutter.plugin.common.EventChannel;
import vj.f8;

/* loaded from: classes9.dex */
public final class o0 implements f8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f289063a;

    public o0(u0 u0Var) {
        this.f289063a = u0Var;
    }

    @Override // vj.f8
    public void a() {
        EventChannel.EventSink eventSink = this.f289063a.f289084g;
        if (eventSink != null) {
            eventSink.success(0);
        }
    }
}

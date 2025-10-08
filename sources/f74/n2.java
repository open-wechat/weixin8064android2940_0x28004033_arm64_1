package f74;

import io.flutter.plugin.common.EventChannel;

/* loaded from: classes9.dex */
public final class n2 implements vj.f8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f226852a;

    public n2(v2 v2Var) {
        this.f226852a = v2Var;
    }

    @Override // vj.f8
    public void a() {
        EventChannel.EventSink eventSink = this.f226852a.f227052h;
        if (eventSink != null) {
            eventSink.success(0);
        }
    }
}

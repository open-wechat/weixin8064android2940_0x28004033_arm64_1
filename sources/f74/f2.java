package f74;

import io.flutter.plugin.common.EventChannel;

/* loaded from: classes9.dex */
public final class f2 implements EventChannel.StreamHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f226683d;

    public f2(v2 v2Var) {
        this.f226683d = v2Var;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.f226683d.f227052h = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        kotlin.jvm.internal.o.g(eventSink, "eventSink");
        if (obj != null && (obj instanceof String) && kotlin.jvm.internal.o.b(obj, "interruptEvent")) {
            this.f226683d.f227052h = eventSink;
        }
    }
}

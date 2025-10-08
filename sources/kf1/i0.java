package kf1;

import io.flutter.plugin.common.EventChannel;

/* loaded from: classes9.dex */
public final class i0 implements EventChannel.StreamHandler {

    /* renamed from: d */
    public final /* synthetic */ u0 f289039d;

    public i0(u0 u0Var) {
        this.f289039d = u0Var;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.f289039d.f289084g = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        kotlin.jvm.internal.o.g(eventSink, "eventSink");
        if (obj != null && (obj instanceof String) && kotlin.jvm.internal.o.b(obj, "interruptEvent")) {
            this.f289039d.f289084g = eventSink;
        }
    }
}

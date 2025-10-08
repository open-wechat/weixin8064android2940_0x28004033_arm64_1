package lr2;

import io.flutter.plugin.common.EventChannel;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a implements EventChannel.StreamHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f299331d;

    public a(b bVar) {
        this.f299331d = bVar;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.f299331d.f299336h = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        o.g(eventSink, "eventSink");
        this.f299331d.f299336h = eventSink;
    }
}

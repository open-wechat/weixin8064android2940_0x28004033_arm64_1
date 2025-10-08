package a8;

import android.app.Activity;
import android.view.OrientationEventListener;
import io.flutter.plugin.common.EventChannel;

/* loaded from: classes12.dex */
public class b implements EventChannel.StreamHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f1525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f1526e;

    public b(c cVar, Activity activity) {
        this.f1526e = cVar;
        this.f1525d = activity;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        c cVar = this.f1526e;
        OrientationEventListener orientationEventListener = cVar.f1530g;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            cVar.f1530g = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        a aVar = new a(this, this.f1525d, eventSink);
        c cVar = this.f1526e;
        cVar.f1530g = aVar;
        if (cVar.f1530g.canDetectOrientation()) {
            cVar.f1530g.enable();
        } else {
            eventSink.error("SensorError", "Cannot detect sensors. Not enabled", null);
        }
    }
}

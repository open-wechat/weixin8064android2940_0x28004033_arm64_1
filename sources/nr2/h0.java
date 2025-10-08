package nr2;

import io.flutter.plugin.common.EventChannel;

/* loaded from: classes14.dex */
public class h0 implements EventChannel.StreamHandler {

    /* renamed from: d */
    public final /* synthetic */ q0 f313456d;

    public h0(q0 q0Var) {
        this.f313456d = q0Var;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        x0 x0Var = this.f313456d.f313493i;
        x0Var.f313527a = null;
        x0Var.a();
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        x0 x0Var = this.f313456d.f313493i;
        x0Var.f313527a = eventSink;
        x0Var.a();
    }
}

package dz0;

import io.flutter.plugin.common.EventChannel;

/* loaded from: classes8.dex */
public final class j9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k9 f217235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f217236e;

    public j9(k9 k9Var, String str) {
        this.f217235d = k9Var;
        this.f217236e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EventChannel.EventSink eventSink = this.f217235d.f217254d;
        if (eventSink != null) {
            eventSink.success(this.f217236e);
        }
    }
}

package kd0;

import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class d implements EventChannel.EventSink {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f288416a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public boolean f288417b = false;

    public final void a() {
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void endOfStream() {
        b bVar = new b(null);
        if (!this.f288417b) {
            this.f288416a.add(bVar);
        }
        a();
        this.f288417b = true;
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void error(String str, String str2, Object obj) {
        c cVar = new c(str, str2, obj);
        if (!this.f288417b) {
            this.f288416a.add(cVar);
        }
        a();
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void success(Object obj) {
        if (!this.f288417b) {
            this.f288416a.add(obj);
        }
        a();
    }
}

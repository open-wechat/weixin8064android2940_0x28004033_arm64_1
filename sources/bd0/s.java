package bd0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.HandlerThread;
import io.flutter.embedding.android.FlutterActivity;

/* loaded from: classes12.dex */
public final class s implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final s f14429a = new s();

    @Override // bd0.p0
    public boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return false;
    }

    @Override // bd0.p0
    public void b(q1 routeInfo) {
        kotlin.jvm.internal.o.g(routeInfo, "routeInfo");
    }

    @Override // bd0.p0
    public boolean c() {
        return false;
    }

    @Override // bd0.p0
    public Class d() {
        return FlutterActivity.class;
    }

    @Override // bd0.p0
    public void e(o0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // bd0.p0
    public void f(o0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // bd0.p0
    public HandlerThread g(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        throw new RuntimeException("FlutterDefaultConfig cannot create HandlerThread");
    }

    @Override // bd0.p0
    public Point getDisplayRealSize(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new Point();
    }

    @Override // bd0.p0
    public void h(z0 engine) {
        kotlin.jvm.internal.o.g(engine, "engine");
    }

    @Override // bd0.p0
    public Activity i() {
        return null;
    }
}

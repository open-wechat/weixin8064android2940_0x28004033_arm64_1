package rf5;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes12.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    public final MethodChannel f345218b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel.MethodCallHandler f345219c;

    /* renamed from: e, reason: collision with root package name */
    public final MethodChannel.MethodCallHandler f345221e;

    /* renamed from: a, reason: collision with root package name */
    public boolean f345217a = true;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedBlockingQueue f345220d = new LinkedBlockingQueue();

    public b(BinaryMessenger binaryMessenger, String str) {
        a aVar = new a(this);
        this.f345221e = aVar;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, str);
        this.f345218b = methodChannel;
        methodChannel.setMethodCallHandler(aVar);
    }

    public void a(String str, Object obj, MethodChannel.Result result) {
        if (this.f345217a) {
            this.f345218b.invokeMethod(str, obj, result);
            tf5.c.a("WxaRouter.SafeMethodChannel", "invokeMethod invoke method %s", str);
        } else {
            this.f345220d.offer(new c(str, obj, result));
            tf5.c.a("WxaRouter.SafeMethodChannel", "invokeMethod add invoke method %s", str);
        }
    }
}

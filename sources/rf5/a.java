package rf5;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes12.dex */
public class a implements MethodChannel.MethodCallHandler {

    /* renamed from: d */
    public final /* synthetic */ b f345216d;

    public a(b bVar) {
        this.f345216d = bVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        boolean zEquals = str.equals("onDartChannelReady");
        b bVar = this.f345216d;
        if (!zEquals) {
            MethodChannel.MethodCallHandler methodCallHandler = bVar.f345219c;
            if (methodCallHandler != null) {
                methodCallHandler.onMethodCall(methodCall, result);
                return;
            }
            return;
        }
        tf5.c.a("WxaRouter.SafeMethodChannel", "onMethodCall onDartChannelReady", new Object[0]);
        if (bVar.f345217a) {
            return;
        }
        bVar.f345217a = true;
        while (true) {
            LinkedBlockingQueue linkedBlockingQueue = bVar.f345220d;
            if (linkedBlockingQueue.isEmpty()) {
                return;
            }
            c cVar = (c) linkedBlockingQueue.poll();
            if (cVar != null) {
                MethodChannel methodChannel = bVar.f345218b;
                String str2 = cVar.f345222a;
                methodChannel.invokeMethod(str2, cVar.f345223b, cVar.f345224c);
                tf5.c.a("WxaRouter.SafeMethodChannel", "notifyChannelReady doing invoke method %s", str2);
            }
        }
    }
}

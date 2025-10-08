package qf5;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashSet;

/* loaded from: classes12.dex */
public class p implements FlutterPlugin {

    /* renamed from: d */
    public rf5.b f336594d;

    /* renamed from: e */
    public final HashSet f336595e = new HashSet();

    /* renamed from: f */
    public final MethodChannel.MethodCallHandler f336596f = new o(this);

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        tf5.c.c("WxaRouter.WxaRouterPlugin", "onAttachedToEngine", new Object[0]);
        rf5.b bVar = new rf5.b(flutterPluginBinding.getBinaryMessenger(), "com.tencent.wxa/wxa_router");
        this.f336594d = bVar;
        bVar.f345219c = this.f336596f;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        tf5.c.c("WxaRouter.WxaRouterPlugin", "onDetachedFromEngine", new Object[0]);
        rf5.b bVar = this.f336594d;
        if (bVar != null) {
            bVar.f345219c = null;
        }
    }
}

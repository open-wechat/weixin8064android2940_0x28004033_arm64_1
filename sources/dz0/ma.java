package dz0;

import com.tencent.mm.plugin.FlutterScreenshotCallbackPlugin;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes9.dex */
public final class ma extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterScreenshotCallbackPlugin f217283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(FlutterScreenshotCallbackPlugin flutterScreenshotCallbackPlugin) {
        super(0);
        this.f217283d = flutterScreenshotCallbackPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        FlutterScreenshotCallbackPlugin flutterScreenshotCallbackPlugin = this.f217283d;
        com.tencent.mm.sdk.platformtools.m2.j(flutterScreenshotCallbackPlugin.f68224e, "onScreenShot", null);
        MethodChannel methodChannel = flutterScreenshotCallbackPlugin.f68223d;
        if (methodChannel != null) {
            methodChannel.invokeMethod("onScreenShot", null);
        }
        return oh5.f0.f319900a;
    }
}

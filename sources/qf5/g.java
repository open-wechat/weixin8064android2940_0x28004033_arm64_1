package qf5;

import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes12.dex */
public class g implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f336567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f336568b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f336569c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f336570d;

    public g(n nVar, Runnable runnable, String str, m mVar) {
        this.f336570d = nVar;
        this.f336567a = runnable;
        this.f336568b = str;
        this.f336569c = mVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void error(String str, String str2, Object obj) {
        tf5.c.b("WxaRouter.WxaRouter", "invokeMethod %s error. code: %s, message: %s, details: %s", this.f336568b, str, str2, obj.toString());
        ((c) this.f336569c).a();
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void notImplemented() {
        tf5.c.b("WxaRouter.WxaRouter", "invokeMethod %s notImplemented", this.f336568b);
        ((c) this.f336569c).a();
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void success(Object obj) {
        this.f336570d.f336588i.removeCallbacks(this.f336567a);
        tf5.c.c("WxaRouter.WxaRouter", "invokeMethod %s success", this.f336568b);
        ((c) this.f336569c).a();
    }
}

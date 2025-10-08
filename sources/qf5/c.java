package qf5;

import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes12.dex */
public class c implements m {

    /* renamed from: a, reason: collision with root package name */
    public boolean f336553a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f336554b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FlutterEngine f336555c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f336556d;

    public c(n nVar, int i16, FlutterEngine flutterEngine) {
        this.f336556d = nVar;
        this.f336554b = i16;
        this.f336555c = flutterEngine;
    }

    public void a() {
        tf5.c.c("WxaRouter.WxaRouter", "destroy engine: %d", Integer.valueOf(this.f336554b));
        if (this.f336553a) {
            return;
        }
        n.a(this.f336556d, this.f336555c);
        this.f336553a = true;
    }
}

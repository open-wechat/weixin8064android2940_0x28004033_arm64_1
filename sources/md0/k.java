package md0;

import com.tencent.mm.flutter.ui.FlutterViewEngine;
import io.flutter.Log;

/* loaded from: classes12.dex */
public final class k implements v {

    /* renamed from: a */
    public final /* synthetic */ FlutterViewEngine f303906a;

    public k(FlutterViewEngine flutterViewEngine) {
        this.f303906a = flutterViewEngine;
    }

    @Override // md0.v
    public void b() {
        FlutterViewEngine flutterViewEngine = this.f303906a;
        Log.i(flutterViewEngine.D, "onEnterAnimBegin");
        flutterViewEngine.f64150y = true;
    }

    @Override // md0.v
    public void e() {
        FlutterViewEngine flutterViewEngine = this.f303906a;
        flutterViewEngine.f64150y = false;
        Log.i(flutterViewEngine.D, "onEnterAnimEnd");
        if (flutterViewEngine.f()) {
            flutterViewEngine.k();
        }
    }
}

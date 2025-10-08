package md0;

import com.tencent.mm.flutter.ui.FlutterViewEngine;
import io.flutter.Log;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import oh5.f0;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterViewEngine f303914d;

    /* renamed from: e */
    public final /* synthetic */ FlutterRenderer f303915e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(FlutterViewEngine flutterViewEngine, FlutterRenderer flutterRenderer) {
        super(0);
        this.f303914d = flutterViewEngine;
        this.f303915e = flutterRenderer;
    }

    @Override // di5.a
    public Object invoke() {
        FlutterViewEngine flutterViewEngine = this.f303914d;
        Log.i(flutterViewEngine.D, "waitNextFrameSwitchSurface");
        o oVar = new o(flutterViewEngine);
        FlutterRenderer flutterRenderer = this.f303915e;
        flutterRenderer.onNextFrameDisplayed(oVar);
        flutterRenderer.requestDrawLastFrame();
        return f0.f319900a;
    }
}

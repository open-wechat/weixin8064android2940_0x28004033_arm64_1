package ke;

import com.tencent.mm.sdk.platformtools.x3;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class i0 implements FlutterUiDisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f288633a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FlutterRenderer f288634b;

    public i0(kotlinx.coroutines.q qVar, FlutterRenderer flutterRenderer) {
        this.f288633a = qVar;
        this.f288634b = flutterRenderer;
        ((kotlinx.coroutines.r) qVar).l(new g0(flutterRenderer, this));
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        kotlinx.coroutines.q qVar = this.f288633a;
        if (((kotlinx.coroutines.r) qVar).m()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
        x3.h(new h0(this.f288634b, this));
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
    }
}

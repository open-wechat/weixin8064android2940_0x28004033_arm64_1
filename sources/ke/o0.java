package ke;

import android.view.Choreographer;
import io.flutter.embedding.engine.renderer.FlutterRenderer;

/* loaded from: classes8.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterRenderer f288671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f288672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Choreographer.FrameCallback f288673f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(FlutterRenderer flutterRenderer, p0 p0Var, Choreographer.FrameCallback frameCallback) {
        super(1);
        this.f288671d = flutterRenderer;
        this.f288672e = p0Var;
        this.f288673f = frameCallback;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f288671d.removeIsDisplayingFlutterUiListener(this.f288672e);
        Choreographer.getInstance().removeFrameCallback(this.f288673f);
        return oh5.f0.f319900a;
    }
}

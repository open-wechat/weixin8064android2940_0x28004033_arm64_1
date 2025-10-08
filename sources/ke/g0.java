package ke;

import io.flutter.embedding.engine.renderer.FlutterRenderer;

/* loaded from: classes8.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FlutterRenderer f288607d;

    /* renamed from: e */
    public final /* synthetic */ i0 f288608e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(FlutterRenderer flutterRenderer, i0 i0Var) {
        super(1);
        this.f288607d = flutterRenderer;
        this.f288608e = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f288607d.removeIsDisplayingFlutterUiListener(this.f288608e);
        return oh5.f0.f319900a;
    }
}

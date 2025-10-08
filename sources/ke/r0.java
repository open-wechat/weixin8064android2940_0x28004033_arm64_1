package ke;

import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f288680d;

    /* renamed from: e, reason: collision with root package name */
    public Object f288681e;

    /* renamed from: f, reason: collision with root package name */
    public int f288682f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u0 f288683g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f288684h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(u0 u0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f288683g = u0Var;
        this.f288684h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f288683g, this.f288684h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288682f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u0 u0Var = this.f288683g;
            this.f288680d = u0Var;
            di5.a aVar2 = this.f288684h;
            this.f288681e = aVar2;
            this.f288682f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            FlutterRenderer flutterRendererObtainRenderer = SkylineLogic.obtainRenderer(u0Var.f288699c);
            kotlin.jvm.internal.o.d(flutterRendererObtainRenderer);
            q0 q0Var = new q0(aVar2);
            p0 p0Var = new p0(q0Var);
            rVar.l(new o0(flutterRendererObtainRenderer, p0Var, q0Var));
            flutterRendererObtainRenderer.addIsDisplayingFlutterUiListener(p0Var);
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}

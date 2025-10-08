package x1;

import a2.a1;
import a2.e0;
import a2.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f419354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f419355e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f419356f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f419357g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f419358h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(float f16, a1 a1Var, boolean z16, long j16, long j17) {
        super(1);
        this.f419354d = f16;
        this.f419355e = a1Var;
        this.f419356f = z16;
        this.f419357g = j16;
        this.f419358h = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e0 graphicsLayer = (e0) obj;
        kotlin.jvm.internal.o.g(graphicsLayer, "$this$graphicsLayer");
        x0 x0Var = (x0) graphicsLayer;
        x0Var.f758i = this.f419354d * x0Var.getDensity();
        a1 a1Var = this.f419355e;
        kotlin.jvm.internal.o.g(a1Var, "<set-?>");
        x0Var.f766t = a1Var;
        x0Var.f767u = this.f419356f;
        x0Var.f759m = this.f419357g;
        x0Var.f760n = this.f419358h;
        return f0.f319900a;
    }
}

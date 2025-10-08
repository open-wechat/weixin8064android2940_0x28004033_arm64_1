package ft0;

import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.e0;
import oh5.f0;
import x0.p2;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e0 f233331d;

    /* renamed from: e */
    public final /* synthetic */ p2 f233332e;

    /* renamed from: f */
    public final /* synthetic */ e0 f233333f;

    /* renamed from: g */
    public final /* synthetic */ n f233334g;

    /* renamed from: h */
    public final /* synthetic */ boolean f233335h;

    /* renamed from: i */
    public final /* synthetic */ int f233336i;

    /* renamed from: m */
    public final /* synthetic */ c0 f233337m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e0 e0Var, p2 p2Var, e0 e0Var2, n nVar, boolean z16, int i16, c0 c0Var) {
        super(1);
        this.f233331d = e0Var;
        this.f233332e = p2Var;
        this.f233333f = e0Var2;
        this.f233334g = nVar;
        this.f233335h = z16;
        this.f233336i = i16;
        this.f233337m = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0.n animateDecay = (v0.n) obj;
        kotlin.jvm.internal.o.g(animateDecay, "$this$animateDecay");
        float fFloatValue = ((Number) animateDecay.b()).floatValue();
        e0 e0Var = this.f233331d;
        float f16 = fFloatValue - e0Var.f292774d;
        p2 p2Var = this.f233332e;
        float fA = p2Var.a(f16);
        e0Var.f292774d = ((Number) animateDecay.b()).floatValue();
        this.f233333f.f292774d = ((Number) animateDecay.c()).floatValue();
        if (Math.abs(f16 - fA) > 0.5f) {
            animateDecay.a();
        }
        n nVar = this.f233334g;
        s sVarD = nVar.f233349a.d();
        if (sVarD == null) {
            animateDecay.a();
        } else {
            boolean zD = animateDecay.d();
            int i16 = this.f233336i;
            if (zD && this.f233335h) {
                float fFloatValue2 = ((Number) animateDecay.c()).floatValue();
                c0 c0Var = this.f233337m;
                if (fFloatValue2 > 0.0f && sVarD.a() == i16 - 1) {
                    c0Var.f292771d = true;
                    animateDecay.a();
                } else if (((Number) animateDecay.c()).floatValue() < 0.0f && sVarD.a() == i16) {
                    c0Var.f292771d = true;
                    animateDecay.a();
                }
            }
            if (animateDecay.d() && n.b(nVar, animateDecay, sVarD, i16, new i(p2Var))) {
                animateDecay.a();
            }
        }
        return f0.f319900a;
    }
}

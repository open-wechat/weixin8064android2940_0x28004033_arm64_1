package h1;

import j1.d5;

/* loaded from: classes12.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ float f257523d;

    /* renamed from: e */
    public final /* synthetic */ long f257524e;

    /* renamed from: f */
    public final /* synthetic */ c2.n f257525f;

    /* renamed from: g */
    public final /* synthetic */ d5 f257526g;

    /* renamed from: h */
    public final /* synthetic */ d5 f257527h;

    /* renamed from: i */
    public final /* synthetic */ d5 f257528i;

    /* renamed from: m */
    public final /* synthetic */ d5 f257529m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(float f16, long j16, c2.n nVar, d5 d5Var, d5 d5Var2, d5 d5Var3, d5 d5Var4) {
        super(1);
        this.f257523d = f16;
        this.f257524e = j16;
        this.f257525f = nVar;
        this.f257526g = d5Var;
        this.f257527h = d5Var2;
        this.f257528i = d5Var3;
        this.f257529m = d5Var4;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.i Canvas = (c2.i) obj;
        kotlin.jvm.internal.o.g(Canvas, "$this$Canvas");
        float fFloatValue = ((Number) this.f257527h.getValue()).floatValue();
        d5 d5Var = this.f257528i;
        float fAbs = Math.abs(fFloatValue - ((Number) d5Var.getValue()).floatValue());
        float fFloatValue2 = ((Number) d5Var.getValue()).floatValue() + (((((Number) this.f257526g.getValue()).intValue() * 216.0f) % 360.0f) - 90.0f) + ((Number) this.f257529m.getValue()).floatValue();
        long j16 = this.f257524e;
        float f16 = 2;
        float f17 = fFloatValue2 + (((this.f257523d / (n1.f257607a / f16)) * 57.29578f) / 2.0f);
        float fMax = Math.max(fAbs, 0.1f);
        c2.n nVar = this.f257525f;
        float f18 = nVar.f19081a / f16;
        float fD = z1.k.d(Canvas.a()) - (f16 * f18);
        c2.h.a(Canvas, j16, f17, fMax, false, z1.f.a(f18, f18), z1.l.a(fD, fD), 0.0f, nVar, null, 0, 832, null);
        return oh5.f0.f319900a;
    }
}

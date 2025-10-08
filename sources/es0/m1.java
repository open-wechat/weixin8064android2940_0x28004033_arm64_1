package es0;

import j1.u2;

/* loaded from: classes12.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f223467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f223468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f223469f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f223470g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f223471h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f223472i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f223473m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u2 f223474n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(int i16, boolean z16, float f16, float f17, long j16, float f18, float f19, u2 u2Var) {
        super(1);
        this.f223467d = i16;
        this.f223468e = z16;
        this.f223469f = f16;
        this.f223470g = f17;
        this.f223471h = j16;
        this.f223472i = f18;
        this.f223473m = f19;
        this.f223474n = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.i drawBehind = (c2.i) obj;
        kotlin.jvm.internal.o.g(drawBehind, "$this$drawBehind");
        int iIntValue = ((Number) this.f223474n.getValue()).intValue();
        hi5.g gVar = new hi5.g(iIntValue, iIntValue >> 31);
        for (int i16 = 0; i16 < this.f223467d; i16++) {
            float fB = (this.f223468e ? gVar.b() * 0.9f : 0.0f) + this.f223469f;
            float f16 = this.f223470g;
            float f17 = fB * f16;
            long j16 = this.f223471h;
            float f18 = this.f223472i;
            c2.h.g(drawBehind, j16, z1.f.a(i16 * f18, f16 - f17), z1.l.a(f18 - this.f223473m, f17 * 2), 0.0f, null, null, 0, 120, null);
        }
        return oh5.f0.f319900a;
    }
}

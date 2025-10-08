package h1;

import j1.d5;

/* loaded from: classes12.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j3 f257892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f257893e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f257894f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0.n f257895g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f257896h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f257897i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(j3 j3Var, boolean z16, boolean z17, y0.n nVar, int i16, int i17) {
        super(3);
        this.f257892d = j3Var;
        this.f257893e = z16;
        this.f257894f = z17;
        this.f257895g = nVar;
        this.f257896h = i16;
        this.f257897i = i17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        k0 it = (k0) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(it, "it");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(697243846);
        boolean z16 = it == k0.UnfocusedEmpty ? false : this.f257894f;
        int i16 = (this.f257896h >> 27) & 14;
        int i17 = this.f257897i;
        int i18 = i16 | ((i17 << 3) & y61.h.CTRL_INDEX) | (i17 & 7168);
        y yVar = (y) this.f257892d;
        yVar.getClass();
        y0.n interactionSource = this.f257895g;
        kotlin.jvm.internal.o.g(interactionSource, "interactionSource");
        y0Var.U(727091888);
        d5 d5VarE = j1.r4.e(new a2.y(!this.f257893e ? yVar.f257916r : z16 ? yVar.f257917s : ((Boolean) y0.h.a(interactionSource, y0Var, (i18 >> 6) & 14).getValue()).booleanValue() ? yVar.f257914p : yVar.f257915q), y0Var, 0);
        y0Var.o(false);
        long j16 = ((a2.y) d5VarE.getValue()).f779a;
        y0Var.o(false);
        return new a2.y(j16);
    }
}

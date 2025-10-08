package es0;

/* loaded from: classes12.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ di5.q f223549d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f223550e;

    /* renamed from: f */
    public final /* synthetic */ b1 f223551f;

    /* renamed from: g */
    public final /* synthetic */ int f223552g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(di5.q qVar, di5.a aVar, b1 b1Var, int i16) {
        super(2);
        this.f223549d = qVar;
        this.f223550e = aVar;
        this.f223551f = b1Var;
        this.f223552g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f223552g | 1;
        di5.a aVar = this.f223550e;
        b1 b1Var = this.f223551f;
        z0.i(this.f223549d, aVar, b1Var, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

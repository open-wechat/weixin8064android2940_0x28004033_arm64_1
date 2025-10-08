package es0;

/* loaded from: classes12.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f223398d;

    /* renamed from: e */
    public final /* synthetic */ i1 f223399e;

    /* renamed from: f */
    public final /* synthetic */ int f223400f;

    /* renamed from: g */
    public final /* synthetic */ int f223401g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(String str, i1 i1Var, int i16, int i17) {
        super(2);
        this.f223398d = str;
        this.f223399e = i1Var;
        this.f223400f = i16;
        this.f223401g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f223400f | 1;
        h1.a(this.f223398d, this.f223399e, (j1.o) obj, i16, this.f223401g);
        return oh5.f0.f319900a;
    }
}

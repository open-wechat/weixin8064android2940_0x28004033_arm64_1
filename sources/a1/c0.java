package a1;

/* loaded from: classes12.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ s f133d;

    /* renamed from: e */
    public final /* synthetic */ f1 f134e;

    /* renamed from: f */
    public final /* synthetic */ int f135f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(s sVar, f1 f1Var, int i16) {
        super(2);
        this.f133d = sVar;
        this.f134e = f1Var;
        this.f135f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f135f | 1;
        g0.b(this.f133d, this.f134e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

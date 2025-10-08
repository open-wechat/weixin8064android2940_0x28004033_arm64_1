package h1;

/* loaded from: classes12.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2.o1 f257654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f257655e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f257656f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(w2.o1 o1Var, di5.p pVar, int i16) {
        super(2);
        this.f257654d = o1Var;
        this.f257655e = pVar;
        this.f257656f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f257656f | 1;
        v4.a(this.f257654d, this.f257655e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

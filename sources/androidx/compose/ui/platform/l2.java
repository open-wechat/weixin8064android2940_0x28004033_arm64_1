package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2.r1 f6295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f6296e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f6297f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6298g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(q2.r1 r1Var, f4 f4Var, di5.p pVar, int i16) {
        super(2);
        this.f6295d = r1Var;
        this.f6296e = f4Var;
        this.f6297f = pVar;
        this.f6298g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f6298g | 1;
        f4 f4Var = this.f6296e;
        di5.p pVar = this.f6297f;
        m2.a(this.f6295d, f4Var, pVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

package ls0;

/* loaded from: classes6.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f299913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f299914f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(String str, l7 l7Var, Integer num) {
        super(1);
        this.f299912d = str;
        this.f299913e = l7Var;
        this.f299914f = num;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder("buildTemplate: ");
        String str = this.f299912d;
        sb6.append(str);
        sb6.append(" try cancel");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        l7 l7Var = this.f299913e;
        kotlinx.coroutines.l.d(l7Var.f299797e, null, null, new o5(str, l7Var, this.f299914f, null), 3, null);
        return oh5.f0.f319900a;
    }
}

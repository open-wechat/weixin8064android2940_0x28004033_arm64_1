package f1;

/* loaded from: classes12.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f224957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c5 c5Var) {
        super(1);
        this.f224957d = c5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w2.d it = (w2.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        di5.l lVar = this.f224957d.f224987o;
        String str = it.f388478d;
        int length = str.length();
        ((a5) lVar).invoke(new c3.e0(str, w2.n1.a(length, length), (w2.m1) null, 4, (kotlin.jvm.internal.i) null));
        return Boolean.TRUE;
    }
}

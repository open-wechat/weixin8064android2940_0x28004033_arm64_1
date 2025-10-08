package bf;

/* loaded from: classes8.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f14970d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(c1 c1Var) {
        super(1);
        this.f14970d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u81.i it = (u81.i) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.f371350b = false;
        it.f371352d = false;
        t21.c cVar = it.f371349a.f360317a;
        String str = cVar != null ? cVar.f360311i : null;
        t21.c cVar2 = this.f14970d.c().f360317a;
        if (kotlin.jvm.internal.o.b(str, cVar2 != null ? cVar2.f360311i : null)) {
            it.f371352d = true;
            it.f371351c = false;
            it.f371350b = true;
        }
        return oh5.f0.f319900a;
    }
}

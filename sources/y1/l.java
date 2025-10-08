package y1;

/* loaded from: classes12.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f428662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar) {
        super(1);
        this.f428662d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p destination = (p) obj;
        kotlin.jvm.internal.o.g(destination, "destination");
        if (kotlin.jvm.internal.o.b(destination, this.f428662d)) {
            return Boolean.FALSE;
        }
        if (destination.f428672d == null) {
            throw new IllegalStateException("Move focus landed at the root.".toString());
        }
        k0.f(destination);
        return Boolean.TRUE;
    }
}

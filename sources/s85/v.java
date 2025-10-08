package s85;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ de4.t f354006d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(de4.t tVar) {
        super(1);
        this.f354006d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l callback = (di5.l) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        ((s95.o) bv4.n0.c(s95.o.class)).Ag(this.f354006d);
        callback.invoke(Boolean.TRUE);
        return oh5.f0.f319900a;
    }
}

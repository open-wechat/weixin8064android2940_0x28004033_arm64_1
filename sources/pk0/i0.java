package pk0;

/* loaded from: classes8.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f327884d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var) {
        super(2);
        this.f327884d = j0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String event = (String) obj;
        String param = (String) obj2;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(param, "param");
        this.f327884d.d0(event, param);
        return oh5.f0.f319900a;
    }
}

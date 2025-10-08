package x0;

/* loaded from: classes12.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2.f f419005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f419006e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(m2.f fVar, kotlin.jvm.internal.e0 e0Var) {
        super(2);
        this.f419005d = fVar;
        this.f419006e = e0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l2.s event = (l2.s) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        kotlin.jvm.internal.o.g(event, "event");
        m2.g.a(this.f419005d, event);
        event.a();
        this.f419006e.f292774d = fFloatValue;
        return oh5.f0.f319900a;
    }
}

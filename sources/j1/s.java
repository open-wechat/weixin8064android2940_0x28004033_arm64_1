package j1;

/* loaded from: classes12.dex */
public final class s extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f275782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f275783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f275784f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(di5.a aVar, d dVar, int i16) {
        super(3);
        this.f275782d = aVar;
        this.f275783e = dVar;
        this.f275784f = i16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        Object objInvoke = this.f275782d.invoke();
        d anchor = this.f275783e;
        kotlin.jvm.internal.o.g(anchor, "anchor");
        slots.L(slots.c(anchor), objInvoke);
        applier.f(this.f275784f, objInvoke);
        applier.h(objInvoke);
        return oh5.f0.f319900a;
    }
}

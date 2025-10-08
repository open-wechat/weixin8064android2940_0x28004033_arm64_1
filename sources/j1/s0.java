package j1;

/* loaded from: classes12.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f275785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(d dVar) {
        super(3);
        this.f275785d = dVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        d anchor = this.f275785d;
        kotlin.jvm.internal.o.g(anchor, "anchor");
        slots.j(slots.c(anchor));
        return oh5.f0.f319900a;
    }
}

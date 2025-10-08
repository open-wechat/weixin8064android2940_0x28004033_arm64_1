package j1;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f275792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275793e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(d dVar, int i16) {
        super(3);
        this.f275792d = dVar;
        this.f275793e = i16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        d anchor = this.f275792d;
        kotlin.jvm.internal.o.g(anchor, "anchor");
        Object objV = slots.v(slots.c(anchor));
        applier.i();
        applier.g(this.f275793e, objV);
        return oh5.f0.f319900a;
    }
}

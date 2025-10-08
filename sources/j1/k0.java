package j1;

/* loaded from: classes12.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f275688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Object[] objArr) {
        super(3);
        this.f275688d = objArr;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g((n4) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        for (Object obj4 : this.f275688d) {
            applier.h(obj4);
        }
        return oh5.f0.f319900a;
    }
}

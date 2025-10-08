package j1;

/* loaded from: classes12.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f275754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(int i16) {
        super(3);
        this.f275754d = i16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g((n4) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        for (int i16 = 0; i16 < this.f275754d; i16++) {
            applier.i();
        }
        return oh5.f0.f319900a;
    }
}

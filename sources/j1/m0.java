package j1;

/* loaded from: classes12.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f275706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f275708f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(int i16, int i17, int i18) {
        super(3);
        this.f275706d = i16;
        this.f275707e = i17;
        this.f275708f = i18;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g((n4) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        applier.e(this.f275706d, this.f275707e, this.f275708f);
        return oh5.f0.f319900a;
    }
}

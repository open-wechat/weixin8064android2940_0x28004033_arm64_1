package om0;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.r f320706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f320707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f320708f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f320709g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(di5.r rVar, di5.a aVar, di5.a aVar2, r0 r0Var) {
        super(1);
        this.f320706d = rVar;
        this.f320707e = aVar;
        this.f320708f = aVar2;
        this.f320709g = r0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        im0.g $receiver = (im0.g) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        $receiver.f270881h = this.f320706d;
        $receiver.f270882i = this.f320707e;
        $receiver.f270884k = this.f320708f;
        $receiver.f270892s = true;
        $receiver.f270883j = new e0(this.f320709g);
        return oh5.f0.f319900a;
    }
}

package om0;

/* loaded from: classes13.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.r f320718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f320719e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f320720f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f320721g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(di5.r rVar, di5.a aVar, di5.a aVar2, r0 r0Var) {
        super(1);
        this.f320718d = rVar;
        this.f320719e = aVar;
        this.f320720f = aVar2;
        this.f320721g = r0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        im0.g $receiver = (im0.g) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        $receiver.f270881h = this.f320718d;
        $receiver.f270882i = this.f320719e;
        $receiver.f270884k = this.f320720f;
        $receiver.f270892s = true;
        $receiver.f270883j = new g0(this.f320721g);
        return oh5.f0.f319900a;
    }
}

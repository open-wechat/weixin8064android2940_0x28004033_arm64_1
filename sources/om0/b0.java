package om0;

/* loaded from: classes13.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ di5.p f320677d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f320678e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(di5.p pVar, di5.a aVar) {
        super(1);
        this.f320677d = pVar;
        this.f320678e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jm0.b $receiver = (jm0.b) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 161L, 1L, false);
        $receiver.f280957c = this.f320677d;
        $receiver.f280958d = this.f320678e;
        $receiver.f280960f = true;
        return oh5.f0.f319900a;
    }
}

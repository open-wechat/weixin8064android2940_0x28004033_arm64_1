package fl0;

/* loaded from: classes11.dex */
public final class q extends yg.o2 {

    /* renamed from: e */
    public final /* synthetic */ r f231150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, r rVar2) {
        super(rVar, rVar2);
        this.f231150e = rVar;
    }

    @Override // yg.o2
    public yg.d3 a() {
        r rVar = (r) this.f436475b;
        String str = rVar.f231156d;
        r rVar2 = this.f231150e;
        Number number = yg.p2.a(rVar2.f231157e, rVar.f231157e).f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        int iIntValue = number.intValue();
        Number number2 = yg.p2.a(rVar2.f231158f, rVar.f231158f).f436542a;
        kotlin.jvm.internal.o.f(number2, "get(...)");
        return new r(str, iIntValue, number2.longValue());
    }
}

package u64;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f370343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar) {
        super(0);
        this.f370343d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f370343d;
        if (rVar.f370364s) {
            rVar.f(rVar.f370367v);
        } else {
            di5.a aVar = rVar.f370351f;
            if (aVar != null) {
                aVar.invoke();
            }
            this.f370343d.c();
        }
        return oh5.f0.f319900a;
    }
}

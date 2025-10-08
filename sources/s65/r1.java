package s65;

/* loaded from: classes12.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ di5.p f352615d;

    /* renamed from: e */
    public final /* synthetic */ int f352616e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(di5.p pVar, int i16) {
        super(2);
        this.f352615d = pVar;
        this.f352616e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f352616e | 1;
        s1.a(this.f352615d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

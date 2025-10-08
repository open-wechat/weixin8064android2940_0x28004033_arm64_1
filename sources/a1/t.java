package a1;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ u f317d;

    /* renamed from: e */
    public final /* synthetic */ int f318e;

    /* renamed from: f */
    public final /* synthetic */ int f319f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, int i16, int i17) {
        super(2);
        this.f317d = uVar;
        this.f318e = i16;
        this.f319f = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f319f | 1;
        this.f317d.d(this.f318e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

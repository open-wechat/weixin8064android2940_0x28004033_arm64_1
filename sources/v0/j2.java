package v0;

/* loaded from: classes12.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ k2 f377485d;

    /* renamed from: e */
    public final /* synthetic */ Object f377486e;

    /* renamed from: f */
    public final /* synthetic */ int f377487f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(k2 k2Var, Object obj, int i16) {
        super(2);
        this.f377485d = k2Var;
        this.f377486e = obj;
        this.f377487f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f377487f | 1;
        this.f377485d.h(this.f377486e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

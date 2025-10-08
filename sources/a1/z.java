package a1;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f341e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f342f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f343g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, g gVar, int i16, int i17) {
        super(2);
        this.f340d = a0Var;
        this.f341e = gVar;
        this.f342f = i16;
        this.f343g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f343g | 1;
        g gVar = this.f341e;
        int i17 = this.f342f;
        this.f340d.a(gVar, i17, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

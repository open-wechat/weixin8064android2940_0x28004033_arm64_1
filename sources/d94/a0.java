package d94;

/* loaded from: classes14.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f209242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f209243e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f209244f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, float f16, String str) {
        super(1);
        this.f209242d = b0Var;
        this.f209243e = f16;
        this.f209244f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e94.g it = (e94.g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.e(this.f209242d, this.f209243e, this.f209244f);
        return oh5.f0.f319900a;
    }
}

package ei0;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f221471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wm4.r0 f221472f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v0 v0Var, String str, wm4.r0 r0Var) {
        super(0);
        this.f221470d = v0Var;
        this.f221471e = str;
        this.f221472f = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        wm4.s0 s0Var = this.f221470d.H;
        String str = this.f221471e;
        if (str == null) {
            str = "";
        }
        ((wm4.d1) s0Var).c(str, this.f221472f);
        return oh5.f0.f319900a;
    }
}

package tk4;

/* loaded from: classes8.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365289d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z0 z0Var) {
        super(0);
        this.f365289d = z0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("MicroMsg.WebViewVideoPluginHandler");
        z0 z0Var = this.f365289d;
        sb6.append(z0Var.q());
        sb6.append('-');
        sb6.append(z0Var.hashCode());
        return sb6.toString();
    }
}

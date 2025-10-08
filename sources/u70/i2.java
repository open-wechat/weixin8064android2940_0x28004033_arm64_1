package u70;

/* loaded from: classes.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f370497d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(k2 k2Var) {
        super(0);
        this.f370497d = k2Var;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = f0.f370466a;
        String username = this.f370497d.getUsername();
        kotlin.jvm.internal.o.f(username, "<get-username>(...)");
        return f0Var.e(username);
    }
}

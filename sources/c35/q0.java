package c35;

/* loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s0 f19427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var) {
        super(0);
        this.f19427d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f19427d.getIntent().getStringExtra("INTENT_KEY_PAGE_SESSION_ID");
        return stringExtra == null ? "" : stringExtra;
    }
}

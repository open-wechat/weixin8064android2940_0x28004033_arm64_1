package c35;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s0 f19420d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(s0 s0Var) {
        super(0);
        this.f19420d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f19420d.getIntent().getIntExtra("INTENT_KEY_ORIGIN_USER_COUNT", 0));
    }
}

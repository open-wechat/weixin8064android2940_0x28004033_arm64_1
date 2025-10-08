package j35;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f276541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(n0 n0Var) {
        super(0);
        this.f276541d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f276541d.getIntent().getBooleanExtra("key_forceLightMode", false));
    }
}

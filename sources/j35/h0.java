package j35;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f276546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(n0 n0Var) {
        super(0);
        this.f276546d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f276546d.getIntent().getIntExtra("openMenuStyle", 0));
    }
}

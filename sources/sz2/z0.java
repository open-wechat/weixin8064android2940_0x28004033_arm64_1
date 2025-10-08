package sz2;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f360011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(h1 h1Var) {
        super(0);
        this.f360011d = h1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f360011d.getIntent().getIntExtra("openMenuStyle", 21));
    }
}

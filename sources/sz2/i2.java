package sz2;

/* loaded from: classes.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n2 f359888d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(n2 n2Var) {
        super(0);
        this.f359888d = n2Var;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f359888d.getIntent().getStringExtra("label_id");
    }
}

package sz2;

/* loaded from: classes.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n2 f359906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(n2 n2Var) {
        super(0);
        this.f359906d = n2Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f359906d.getIntent().getIntExtra("key_label_click_source", 0));
    }
}

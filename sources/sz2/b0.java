package sz2;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f359832d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var) {
        super(0);
        this.f359832d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f359832d.getIntent().getIntExtra("key_label_click_source", 0));
    }
}

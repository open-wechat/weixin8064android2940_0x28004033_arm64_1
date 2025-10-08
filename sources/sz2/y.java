package sz2;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f360007d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d0 d0Var) {
        super(0);
        this.f360007d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f360007d.getIntent().getStringExtra("label_id");
    }
}

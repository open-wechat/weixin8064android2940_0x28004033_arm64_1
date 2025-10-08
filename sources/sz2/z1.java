package sz2;

/* loaded from: classes.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c2 f360012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(c2 c2Var) {
        super(0);
        this.f360012d = c2Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f360012d.getIntent().getStringExtra("label_id");
        return stringExtra == null ? "" : stringExtra;
    }
}

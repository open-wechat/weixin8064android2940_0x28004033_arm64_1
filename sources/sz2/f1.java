package sz2;

/* loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h1 f359855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(h1 h1Var) {
        super(0);
        this.f359855d = h1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f359855d.getIntent().getStringExtra("block_contact");
        if (stringExtra != null) {
            if (!(!wk5.n0.K(stringExtra))) {
                stringExtra = null;
            }
            String str = stringExtra;
            if (str != null) {
                return wk5.n0.b0(str, new String[]{","}, false, 0, 6, null);
            }
        }
        return ph5.p0.f327427d;
    }
}

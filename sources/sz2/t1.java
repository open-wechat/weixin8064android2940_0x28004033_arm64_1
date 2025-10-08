package sz2;

/* loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u1 f359978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var) {
        super(0);
        this.f359978d = u1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f359978d.getIntent().getStringExtra("INTENT_KEY_SEARCH_LABEL_USERNAME_LIST");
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

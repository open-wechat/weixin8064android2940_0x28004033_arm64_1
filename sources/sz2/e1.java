package sz2;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h1 f359849d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var) {
        super(0);
        this.f359849d = h1Var;
    }

    @Override // di5.a
    public Object invoke() {
        h1 h1Var = this.f359849d;
        String stringExtra = h1Var.getIntent().getStringExtra("key_rightButtonWord");
        if (stringExtra != null) {
            if (!(!wk5.n0.K(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                return stringExtra;
            }
        }
        return h1Var.getString(R.string.mb3);
    }
}

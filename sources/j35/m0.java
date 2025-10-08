package j35;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f276559d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var) {
        super(0);
        this.f276559d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f276559d;
        String stringExtra = n0Var.getIntent().getStringExtra("key_rightButtonWord");
        if (stringExtra != null) {
            if (!(!wk5.n0.K(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                return stringExtra;
            }
        }
        return n0Var.getString(R.string.v5);
    }
}

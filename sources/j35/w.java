package j35;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f276587d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d0 d0Var) {
        super(0);
        this.f276587d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f276587d;
        String stringExtra = d0Var.getIntent().getStringExtra("key_chatroomSessionWord");
        if (stringExtra != null) {
            if (!(!wk5.n0.K(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                return stringExtra;
            }
        }
        return d0Var.getString(R.string.ifz);
    }
}

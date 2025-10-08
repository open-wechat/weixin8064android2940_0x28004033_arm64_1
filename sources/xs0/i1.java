package xs0;

import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes6.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f427381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(b2 b2Var) {
        super(0);
        this.f427381d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f427381d;
        b2Var.T3().dismiss();
        u7.g(b2Var.getContext(), b2Var.getString(R.string.gvm));
        b2Var.o4(4);
        b2Var.getContext().setResult(0);
        b2Var.getContext().finish();
        return oh5.f0.f319900a;
    }
}

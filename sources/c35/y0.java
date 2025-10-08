package c35;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class y0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ e1 f19456d;

    public y0(int i16, e1 e1Var, int i17) {
        this.f19456d = e1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        e1 e1Var = this.f19456d;
        g4Var.f(1, e1Var.getContext().getString(R.string.mbh));
        g4Var.d(2, e1Var.getContext().getResources().getColor(R.color.a32), e1Var.getContext().getString(R.string.mb7));
    }
}

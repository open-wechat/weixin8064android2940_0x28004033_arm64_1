package te2;

import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class j0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f363956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundCornerConstraintLayout f363957e;

    public j0(com.tencent.mm.ui.widget.dialog.i1 i1Var, RoundCornerConstraintLayout roundCornerConstraintLayout) {
        this.f363956d = i1Var;
        this.f363957e = roundCornerConstraintLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f363956d;
        i1Var.o(null);
        i1Var.o(this.f363957e);
    }
}

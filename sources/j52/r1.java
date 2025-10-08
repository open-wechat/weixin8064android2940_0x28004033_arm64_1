package j52;

import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;

/* loaded from: classes.dex */
public final class r1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f277201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundCornerConstraintLayout f277202e;

    public r1(com.tencent.mm.ui.widget.dialog.i1 i1Var, RoundCornerConstraintLayout roundCornerConstraintLayout) {
        this.f277201d = i1Var;
        this.f277202e = roundCornerConstraintLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f277201d;
        i1Var.o(null);
        i1Var.o(this.f277202e);
    }
}

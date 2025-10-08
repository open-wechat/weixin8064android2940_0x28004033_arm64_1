package y62;

import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes3.dex */
public final class ai implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f430236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f430237e;

    public ai(com.tencent.mm.ui.widget.dialog.i1 i1Var, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f430236d = i1Var;
        this.f430237e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f430236d;
        i1Var.o(null);
        i1Var.o(this.f430237e);
    }
}

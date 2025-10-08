package md2;

import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes3.dex */
public final class e1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f304008e;

    public e1(com.tencent.mm.ui.widget.dialog.i1 i1Var, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f304007d = i1Var;
        this.f304008e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f304007d;
        i1Var.o(null);
        i1Var.o(this.f304008e);
    }
}

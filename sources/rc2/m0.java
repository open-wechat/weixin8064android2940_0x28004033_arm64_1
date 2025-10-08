package rc2;

import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class m0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f344252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f344253e;

    public m0(com.tencent.mm.ui.widget.dialog.i1 i1Var, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f344252d = i1Var;
        this.f344253e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f344252d;
        i1Var.o(null);
        i1Var.o(this.f344253e);
    }
}

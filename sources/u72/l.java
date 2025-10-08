package u72;

import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class l implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f370741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f370742e;

    public l(m mVar, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f370741d = mVar;
        this.f370742e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        m mVar = this.f370741d;
        i1 i1Var = mVar.f370750h;
        if (i1Var != null) {
            i1Var.o(null);
        }
        i1 i1Var2 = mVar.f370750h;
        if (i1Var2 != null) {
            i1Var2.o(this.f370742e);
        }
    }
}

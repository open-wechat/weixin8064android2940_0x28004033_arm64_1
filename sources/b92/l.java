package b92;

import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class l implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f13324e;

    public l(KTVInteractiveWidget kTVInteractiveWidget, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f13323d = kTVInteractiveWidget;
        this.f13324e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        KTVInteractiveWidget kTVInteractiveWidget = this.f13323d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = kTVInteractiveWidget.f105789x;
        if (i1Var != null) {
            i1Var.o(null);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = kTVInteractiveWidget.f105789x;
        if (i1Var2 != null) {
            i1Var2.o(this.f13324e);
        }
    }
}

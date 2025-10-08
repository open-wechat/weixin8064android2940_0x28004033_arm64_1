package pi2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class n implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOrderUI f327493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f327494e;

    public n(FinderLiveOrderUI finderLiveOrderUI, String str) {
        this.f327493d = finderLiveOrderUI;
        this.f327494e = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        FinderLiveOrderUI finderLiveOrderUI = this.f327493d;
        g4Var.g(0, finderLiveOrderUI.getContext().getResources().getString(R.string.esq), R.color.FG_0);
        g4Var.g(1, finderLiveOrderUI.getContext().getResources().getString(R.string.esp, this.f327494e), R.color.FG_0);
    }
}

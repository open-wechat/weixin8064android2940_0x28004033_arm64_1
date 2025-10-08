package pi2;

import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderSearchUI;
import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes10.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveOrderSearchUI f327470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderLiveOrderSearchUI finderLiveOrderSearchUI) {
        super(1);
        this.f327470d = finderLiveOrderSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String query = (String) obj;
        kotlin.jvm.internal.o.g(query, "query");
        FinderLiveOrderSearchUI finderLiveOrderSearchUI = this.f327470d;
        FTSSearchView fTSSearchView = finderLiveOrderSearchUI.f115329z;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(query, null);
        finderLiveOrderSearchUI.U6(query);
        return oh5.f0.f319900a;
    }
}

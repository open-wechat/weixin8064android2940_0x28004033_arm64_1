package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.loader.FinderLivePurchaseContentListLoader;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class qq extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final FinderLivePurchaseListContract.PurchaseListPresenter f127524d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127524d = new FinderLivePurchaseListContract.PurchaseListPresenter(new FinderLivePurchaseContentListLoader(true));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.axy;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        View rootView = getRootView();
        FinderLivePurchaseListContract.PurchaseListPresenter purchaseListPresenter = this.f127524d;
        purchaseListPresenter.i(new FinderLivePurchaseListContract.PurchaseListViewCallback((MMActivity) activity, purchaseListPresenter, rootView));
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(getFragment(), qq1.c.FinderMemberCardListUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(getFragment(), 12, 27010);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Fragment fragment = getFragment();
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        lVarArr[1] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        lVarArr[2] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        lVarArr[3] = new oh5.l("tabtype", "\u4ed8\u8d39\u76f4\u64ad");
        ((kq1.a) vVar).Xd(fragment, ph5.c1.j(lVarArr));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f127524d.onDetach();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127524d = new FinderLivePurchaseListContract.PurchaseListPresenter(new FinderLivePurchaseContentListLoader(true));
    }
}

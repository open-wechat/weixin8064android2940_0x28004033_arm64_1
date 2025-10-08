package com.tencent.mm.plugin.finder.search.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.kt;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import ie0.a;
import j42.k;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import q35.m;
import q35.n;
import q35.v;
import q35.w;
import qk2.f;
import rk2.l;
import rk2.p;
import wk5.n0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016R\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickCancelBtn", "onClickClearTextBtn", "x", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "setLoadingView", "(Landroid/view/View;)V", "loadingView", "y", "getUiContainer", "setUiContainer", "uiContainer", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderSearchBaseUI extends MMFinderUI implements v, m {

    /* renamed from: r, reason: collision with root package name */
    public FTSSearchView f118493r;

    /* renamed from: t, reason: collision with root package name */
    public WxRecyclerAdapter f118495t;

    /* renamed from: u, reason: collision with root package name */
    public RefreshLoadMoreLayout f118496u;

    /* renamed from: v, reason: collision with root package name */
    public RecyclerView f118497v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f118498w;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public View loadingView;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public View uiContainer;

    /* renamed from: q, reason: collision with root package name */
    public final String f118492q = "Finder.FinderSearchBaseUI";

    /* renamed from: s, reason: collision with root package name */
    public String f118494s = "";

    @Override // q35.m
    public boolean G0() {
        String string;
        AbstractCollection dataList;
        hideVKB();
        String totalQuery = W6().getFtsEditText().getTotalQuery();
        if (totalQuery == null || (string = n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            return true;
        }
        m2.j(this.f118492q, "startSearch query:".concat(string), null);
        this.f118494s = string;
        FinderActivitySearchLoader finderActivitySearchLoader = (FinderActivitySearchLoader) T6();
        finderActivitySearchLoader.getClass();
        finderActivitySearchLoader.f118238d = string;
        if (finderActivitySearchLoader.getLastBuffer() != null) {
            finderActivitySearchLoader.setLastBuffer(null);
        }
        if (!finderActivitySearchLoader.getDataList().isEmpty() && (dataList = finderActivitySearchLoader.getDataList()) != null) {
            dataList.clear();
        }
        finderActivitySearchLoader.requestRefresh();
        View view = this.loadingView;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        U6().setVisibility(8);
        V6().setVisibility(8);
        RecyclerView recyclerView = getRecyclerView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
        a.f(recyclerView, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        return false;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    public abstract rk2.o T6();

    public final TextView U6() {
        TextView textView = this.f118498w;
        if (textView != null) {
            return textView;
        }
        o.o("noResultView");
        throw null;
    }

    public final RefreshLoadMoreLayout V6() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118496u;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        o.o("rlLayout");
        throw null;
    }

    public final FTSSearchView W6() {
        FTSSearchView fTSSearchView = this.f118493r;
        if (fTSSearchView != null) {
            return fTSSearchView;
        }
        o.o("searchView");
        throw null;
    }

    @Override // q35.m
    public void X4(int i16, w wVar) {
    }

    public abstract p X6();

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.f118497v;
        if (recyclerView != null) {
            return recyclerView;
        }
        o.o("recyclerView");
        throw null;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        hideVKB();
        finish();
    }

    public void onClickCancelBtn(View view) {
        hideVKB();
        finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        W6().getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f118493r = new FTSSearchView((Context) this, false);
        W6().setSearchViewListener(this);
        W6().getFtsEditText().setHint(getString(R.string.cjk));
        W6().getFtsEditText().setFtsEditTextListener(this);
        W6().getFtsEditText().setCanDeleteTag(false);
        W6().getFtsEditText().g();
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.y(W6());
        }
        WeImageView weImageView = (WeImageView) W6().findViewById(R.id.aa8);
        if (weImageView != null) {
            weImageView.setVisibility(0);
            weImageView.setOnClickListener(new rk2.m(this));
        }
        this.f118494s = "";
        W6().getFtsEditText().m();
        W6().getFtsEditText().s();
        View viewFindViewById = getContext().findViewById(R.id.m6e);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118496u = (RefreshLoadMoreLayout) viewFindViewById;
        RecyclerView recyclerView = V6().getRecyclerView();
        o.g(recyclerView, "<set-?>");
        this.f118497v = recyclerView;
        View viewFindViewById2 = getContext().findViewById(R.id.kcj);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118498w = (TextView) viewFindViewById2;
        View viewFindViewById3 = getContext().findViewById(R.id.im7);
        o.f(viewFindViewById3, "findViewById(...)");
        setLoadingView(viewFindViewById3);
        View viewFindViewById4 = getContext().findViewById(R.id.orv);
        o.f(viewFindViewById4, "findViewById(...)");
        setUiContainer(viewFindViewById4);
        RecyclerView recyclerView2 = getRecyclerView();
        ((f) X6()).getClass();
        recyclerView2.setLayoutManager(new FinderLinearLayoutManager(this));
        X6().getClass();
        ((f) X6()).getClass();
        this.f118495t = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchViewConfig$buildItemCoverts$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == 1) {
                    return new kt();
                }
                k.a("FinderActivitySearchViewConfig", type);
                return new l2();
            }
        }, ((FinderActivitySearchLoader) T6()).getDataList(), true);
        RecyclerView recyclerView3 = getRecyclerView();
        WxRecyclerAdapter wxRecyclerAdapter = this.f118495t;
        if (wxRecyclerAdapter == null) {
            o.o("adapter");
            throw null;
        }
        recyclerView3.setAdapter(wxRecyclerAdapter);
        View viewInflate = ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        RefreshLoadMoreLayout refreshLoadMoreLayoutV6 = V6();
        o.d(viewInflate);
        refreshLoadMoreLayoutV6.setLoadMoreFooter(viewInflate);
        U6().setTextColor(getResources().getColor(R.color.f36062tk));
        getRecyclerView().setOnTouchListener(new rk2.k(this));
        V6().setEnablePullDownHeader(false);
        V6().setActionCallback(new l(this));
        W6().getFtsEditText().n(this.f118494s, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        hideVKB();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
        hideVKB();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, n nVar) {
        String string;
        if (str == null || (string = n0.q0(str).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            View view = this.loadingView;
            if (view == null) {
                o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            U6().setVisibility(8);
            V6().setVisibility(8);
        }
    }

    public final void setLoadingView(View view) {
        o.g(view, "<set-?>");
        this.loadingView = view;
    }

    public final void setUiContainer(View view) {
        o.g(view, "<set-?>");
        this.uiContainer = view;
    }
}

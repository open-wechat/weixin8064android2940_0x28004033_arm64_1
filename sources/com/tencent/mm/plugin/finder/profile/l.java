package com.tencent.mm.plugin.finder.profile;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.l0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f116473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f116474e;

    public l(w wVar, boolean z16, List list) {
        this.f116473d = wVar;
        this.f116474e = list;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        FTSEditTextView ftsEditText;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/FinderProfilePoiHandler$handlePoiList$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f116473d;
        b0 b0Var = wVar.f117587f;
        final Activity activity = wVar.f117582a;
        if (b0Var == null) {
            String str = wVar.f117591j;
            b0 b0Var2 = new b0(activity);
            b0Var2.f116401q = str;
            b0Var2.f116402r = wVar;
            b0Var2.f116398n = new k(wVar);
            wVar.f117587f = b0Var2;
        }
        if (wVar.f117588g == null) {
            int i16 = FinderProfilePoiDrawer.f116368z;
            Window window = activity.getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            b0 b0Var3 = wVar.f117587f;
            m2.j("Finder.FinderProfilePoiDrawer", "createDrawerToAttachWindow ", null);
            final FinderProfilePoiDrawer finderProfilePoiDrawer = new FinderProfilePoiDrawer(activity);
            finderProfilePoiDrawer.setPoiListView(b0Var3);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            j jVar = new j();
            Context context = finderProfilePoiDrawer.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jVar.f116468d = context;
            jVar.f116469e = finderProfilePoiDrawer;
            finderProfilePoiDrawer.setSquaresBackgroundResource(R.drawable.f38346w3);
            finderProfilePoiDrawer.setEnableClickBackgroundToCloseDrawer(true);
            finderProfilePoiDrawer.h(jVar);
            int iG = nk.g(activity);
            layoutParams.bottomMargin = iG;
            m2.j("Finder.FinderProfilePoiDrawer", "[initView] bottomMargin= " + iG, null);
            View decorView = window.getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((FrameLayout) decorView).addView(finderProfilePoiDrawer, layoutParams);
            FrameLayout headerLayout = finderProfilePoiDrawer.getHeaderLayout();
            kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
            View viewInflate = ad.b(activity).inflate(R.layout.f45134b73, headerLayout);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            jVar.f116470f = viewInflate;
            View viewFindViewById = viewInflate.findViewById(R.id.byz);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new i(jVar));
            }
            if (viewFindViewById != null) {
                jVar.g().k(viewFindViewById);
            }
            View view2 = jVar.f116470f;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("header");
                throw null;
            }
            LinearLayout linearLayout = (LinearLayout) view2.findViewById(R.id.f40740d50);
            FinderProfilePoiDrawer finderProfilePoiDrawerG = jVar.g();
            kotlin.jvm.internal.o.d(linearLayout);
            finderProfilePoiDrawerG.k(linearLayout);
            View view3 = jVar.f116470f;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("header");
                throw null;
            }
            FTSSearchView fTSSearchView = (FTSSearchView) view3.findViewById(R.id.d4t);
            FinderProfilePoiDrawer finderProfilePoiDrawerG2 = jVar.g();
            kotlin.jvm.internal.o.d(fTSSearchView);
            finderProfilePoiDrawerG2.k(fTSSearchView);
            RefreshLoadMoreLayout rlLayout = finderProfilePoiDrawer.getCenterLayout();
            kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
            jVar.f116471g = rlLayout;
            kotlin.jvm.internal.o.g(rlLayout.getRecyclerView(), "<set-?>");
            if (b0Var3 != null) {
                View view4 = jVar.f116470f;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("header");
                    throw null;
                }
                RefreshLoadMoreLayout refreshLoadMoreLayout = jVar.f116471g;
                if (refreshLoadMoreLayout == null) {
                    kotlin.jvm.internal.o.o("rlLayout");
                    throw null;
                }
                b0Var3.f116399o = view4;
                refreshLoadMoreLayout.setEnableRefresh(false);
                refreshLoadMoreLayout.setEnableLoadMore(false);
                Context context2 = b0Var3.f116391d;
                View viewInflate2 = ad.b(context2).inflate(R.layout.f45222bk1, (ViewGroup) null);
                b0Var3.f116394g = (MMProcessBar) viewInflate2.findViewById(R.id.m6l);
                refreshLoadMoreLayout.setLoadMoreFooter(viewInflate2);
                refreshLoadMoreLayout.setActionCallback(b0Var3.f116402r);
                b0Var3.f116392e = refreshLoadMoreLayout;
                RecyclerView recyclerView = refreshLoadMoreLayout.getRecyclerView();
                kotlin.jvm.internal.o.g(recyclerView, "<set-?>");
                b0Var3.f116393f = recyclerView;
                z zVar = new z(b0Var3);
                b0Var3.f116397m = zVar;
                RecyclerView recyclerView2 = b0Var3.f116393f;
                if (recyclerView2 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                recyclerView2.setAdapter(zVar);
                RecyclerView recyclerView3 = b0Var3.f116393f;
                if (recyclerView3 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                recyclerView3.setLayoutManager(new LinearLayoutManager(context2));
                b0Var3.c(0);
            }
            FrameLayout loadingLayout = finderProfilePoiDrawer.getLoadingLayout();
            kotlin.jvm.internal.o.g(loadingLayout, "loadingLayout");
            if (activity instanceof FinderProfileUI) {
                ((FinderProfileUI) activity).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.profile.FinderProfilePoiDrawer$Companion$createDrawerToAttachWindow$1
                    @l0(androidx.lifecycle.m.ON_DESTROY)
                    public final void onDestroy() {
                        finderProfilePoiDrawer.b();
                        ((FinderProfileUI) activity).getLifecycle().c(this);
                    }
                });
            }
            wVar.f117588g = finderProfilePoiDrawer;
        }
        b0 b0Var4 = wVar.f117587f;
        List list = this.f116474e;
        if (b0Var4 != null) {
            kotlin.jvm.internal.o.g(list, "list");
            m2.j("Finder.FinderProfilePoiListView", "[initPoiList] list size=" + list.size(), null);
            if (list.size() >= 20) {
                View view5 = b0Var4.f116399o;
                LinearLayout linearLayout2 = view5 != null ? (LinearLayout) view5.findViewById(R.id.f40740d50) : null;
                View view6 = b0Var4.f116399o;
                if ((view6 != null ? view6.getLayoutParams() : null) instanceof LinearLayout.LayoutParams) {
                    View view7 = b0Var4.f116399o;
                    ViewGroup.LayoutParams layoutParams2 = view7 != null ? view7.getLayoutParams() : null;
                    kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams2).bottomMargin = b0Var4.f116391d.getResources().getDimensionPixelSize(R.dimen.f36490c9);
                }
                View view8 = b0Var4.f116399o;
                FTSSearchView fTSSearchView2 = view8 != null ? (FTSSearchView) view8.findViewById(R.id.d4t) : null;
                b0Var4.f116400p = fTSSearchView2;
                if (fTSSearchView2 != null) {
                    fTSSearchView2.f196618d.setVisibility(8);
                    fTSSearchView2.f196620f.setBackgroundResource(R.drawable.abq);
                    fTSSearchView2.f196620f.getLayoutParams().height = fTSSearchView2.getResources().getDimensionPixelSize(R.dimen.f36528d9);
                    fTSSearchView2.f196622h.g();
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) fTSSearchView2.f196622h.getLayoutParams();
                    layoutParams3.width = -2;
                    layoutParams3.setMarginEnd((int) fTSSearchView2.getResources().getDimension(R.dimen.f36462bl));
                    fTSSearchView2.f196622h.setLayoutParams(layoutParams3);
                }
                FTSSearchView fTSSearchView3 = b0Var4.f116400p;
                if (fTSSearchView3 != null && (ftsEditText = fTSSearchView3.getFtsEditText()) != null) {
                    ftsEditText.setFtsEditTextListener(b0Var4);
                }
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                if (linearLayout2 != null) {
                    linearLayout2.setOnClickListener(new a0(linearLayout2, b0Var4));
                }
            }
            LinkedList linkedList = b0Var4.f116395h;
            linkedList.clear();
            linkedList.addAll(list);
            b0Var4.c(linkedList.size());
            z zVar2 = b0Var4.f116397m;
            if (zVar2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            zVar2.notifyDataSetChanged();
        }
        FinderProfilePoiDrawer finderProfilePoiDrawer2 = wVar.f117588g;
        if (finderProfilePoiDrawer2 != null) {
            finderProfilePoiDrawer2.setTopPadding(list.size());
        }
        FinderProfilePoiDrawer finderProfilePoiDrawer3 = wVar.f117588g;
        if (finderProfilePoiDrawer3 != null) {
            RecyclerViewDrawer.s(finderProfilePoiDrawer3, false, false, 0, 7, null);
        }
        CharSequence text = wVar.g().getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        wVar.k(1, string, wVar.f117591j);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/FinderProfilePoiHandler$handlePoiList$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

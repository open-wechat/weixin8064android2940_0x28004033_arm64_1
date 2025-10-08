package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.HeadFooterLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f115409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f115410e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f115411f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderPlayListDrawer f115412g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m0 f115413h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, FrameLayout.LayoutParams layoutParams, View view, FinderPlayListDrawer finderPlayListDrawer, m0 m0Var) {
        super(0);
        this.f115409d = context;
        this.f115410e = layoutParams;
        this.f115411f = view;
        this.f115412g = finderPlayListDrawer;
        this.f115413h = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f115409d;
        int iG = nk.g(context);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawer", "[initView] bottomMargin= " + iG, null);
        FrameLayout.LayoutParams layoutParams = this.f115410e;
        layoutParams.bottomMargin = iG;
        View view = this.f115411f;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FinderPlayListDrawer finderPlayListDrawer = this.f115412g;
        ((FrameLayout) view).addView(finderPlayListDrawer, layoutParams);
        FrameLayout headerLayout = finderPlayListDrawer.getHeaderLayout();
        m0 m0Var = this.f115413h;
        m0Var.getClass();
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        View viewInflate = ad.b(context).inflate(R.layout.b4v, headerLayout);
        View viewFindViewById = viewInflate.findViewById(R.id.d4v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        m0Var.f115443f = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.qek);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        m0Var.f115444g = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.d4r);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        m0Var.f115445h = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ss6);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        m0Var.f115459y = viewFindViewById4;
        m0Var.l().setOnClickListener(new p(context));
        View viewFindViewById5 = viewInflate.findViewById(R.id.ss7);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        m0Var.f115460z = viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.d4s);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        m0Var.f115450p = viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.d4p);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        m0Var.f115451q = viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.d4x);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        m0Var.f115452r = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.ss5);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        m0Var.B = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.f40737ss3);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        m0Var.A = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.f40738ss4);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        m0Var.C = viewFindViewById11;
        ImageView imageView = m0Var.f115452r;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("headerMoreIv");
            throw null;
        }
        imageView.setOnClickListener(new q(m0Var));
        ImageView imageView2 = m0Var.f115452r;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("headerMoreIv");
            throw null;
        }
        s65.a1.h(imageView2, new r(m0Var));
        View viewFindViewById12 = viewInflate.findViewById(R.id.jfo);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        m0Var.f115446i = (TextView) viewFindViewById12;
        TextView textView = m0Var.f115443f;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerTitleTv");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.8f);
        FinderPlayListDrawer finderPlayListDrawerP = m0Var.p();
        View viewFindViewById13 = viewInflate.findViewById(R.id.f40739rj0);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        finderPlayListDrawerP.k(viewFindViewById13);
        FinderPlayListDrawer finderPlayListDrawerP2 = m0Var.p();
        View viewFindViewById14 = viewInflate.findViewById(R.id.ss6);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        finderPlayListDrawerP2.k(viewFindViewById14);
        FinderPlayListDrawer finderPlayListDrawerP3 = m0Var.p();
        View viewFindViewById15 = viewInflate.findViewById(R.id.f40738ss4);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        finderPlayListDrawerP3.k(viewFindViewById15);
        RefreshLoadMoreLayout rlLayout = finderPlayListDrawer.getCenterLayout();
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        m0Var.f115457w = rlLayout;
        View viewInflate2 = ad.b(context).inflate(R.layout.b4z, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        rlLayout.setLoadMoreFooter(viewInflate2);
        rlLayout.setLimitTopRequest(((int) context.getResources().getDimension(R.dimen.f37309zi)) - ((int) context.getResources().getDimension(R.dimen.f36474bu)));
        rlLayout.setDamping(1.85f);
        RecyclerView recyclerView = rlLayout.getRecyclerView();
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(4);
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        recyclerView.setLayoutManager(new FinderLinearLayoutManager(context));
        final t1 t1Var = m0Var.f115441d;
        t1Var.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.playlist.FinderPlayListDrawerPresenter$getAdapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == a2.class.getName().hashCode()) {
                    t1 t1Var2 = t1Var;
                    return new z1(false, t1Var2.f115532i, true, t1Var2.f115546w, 1, null);
                }
                j42.k.a("Finder.FinderPlayListDrawerPresenter", type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, t1Var.f115525b.f115399a, false);
        t1Var.f115529f = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new w0(t1Var);
        recyclerView.setAdapter(wxRecyclerAdapter);
        View viewInflate3 = ad.b(context).inflate(R.layout.f45117di4, (ViewGroup) null, false);
        kotlin.jvm.internal.o.d(viewInflate3);
        HeadFooterLayout.c(rlLayout, viewInflate3, false, 2, null);
        m0Var.f115449o = (TextView) viewInflate3.findViewById(R.id.qel);
        m0Var.f115448n = (FinderCollapsibleTextView) viewInflate3.findViewById(R.id.qem);
        m0Var.f115447m = viewInflate3;
        FrameLayout loadingLayout = finderPlayListDrawer.getLoadingLayout();
        kotlin.jvm.internal.o.g(loadingLayout, "loadingLayout");
        m0Var.f115453s = loadingLayout;
        View viewInflate4 = LayoutInflater.from(context).inflate(R.layout.f45118b50, (ViewGroup) loadingLayout, true);
        View viewFindViewById16 = viewInflate4.findViewById(R.id.kxq);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        m0Var.f115454t = viewFindViewById16;
        View viewFindViewById17 = viewInflate4.findViewById(R.id.kcd);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        m0Var.f115455u = viewFindViewById17;
        View viewFindViewById18 = viewInflate4.findViewById(R.id.m2f);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        m0Var.f115456v = viewFindViewById18;
        View view2 = m0Var.f115454t;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewO = m0Var.o();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewO, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewO, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewS = m0Var.s();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewS, arrayList3.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewS.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewS, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FrameLayout footerLayout = finderPlayListDrawer.getFooterLayout();
        kotlin.jvm.internal.o.g(footerLayout, "footerLayout");
        View viewFindViewById19 = LayoutInflater.from(context).inflate(R.layout.f45113di1, (ViewGroup) footerLayout, true).findViewById(R.id.kqj);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        m0Var.f115458x = viewFindViewById19;
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        b0 b0Var = new b0(context, m0Var, new com.tencent.mm.pluginsdk.forward.m());
        m0Var.E = b0Var;
        b0Var.n();
        return oh5.f0.f319900a;
    }
}

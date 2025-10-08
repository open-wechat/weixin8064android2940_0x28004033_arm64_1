package com.tencent.mm.plugin.finder.uniComments;

import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f122453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f122454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ UniCommentDrawer f122455f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f122456g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d2 f122457h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f122458i;

    public e2(MMFragmentActivity mMFragmentActivity, View view, UniCommentDrawer uniCommentDrawer, FrameLayout.LayoutParams layoutParams, d2 d2Var, boolean z16) {
        this.f122453d = mMFragmentActivity;
        this.f122454e = view;
        this.f122455f = uniCommentDrawer;
        this.f122456g = layoutParams;
        this.f122457h = d2Var;
        this.f122458i = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMFragmentActivity mMFragmentActivity = this.f122453d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.CommentDrawer", "[initView] bottomMargin= " + nk.g(mMFragmentActivity), null);
        View view = this.f122454e;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        UniCommentDrawer uniCommentDrawer = this.f122455f;
        ((FrameLayout) view).addView(uniCommentDrawer, this.f122456g);
        FrameLayout headerLayout = uniCommentDrawer.getHeaderLayout();
        a5 a5Var = (a5) this.f122457h;
        a5Var.getClass();
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        a5Var.f122415i = headerLayout;
        boolean z16 = this.f122458i;
        View viewInflate = z16 ? ad.b(mMFragmentActivity).inflate(R.layout.d2m, headerLayout) : ad.b(mMFragmentActivity).inflate(R.layout.d2l, headerLayout);
        View viewFindViewById = viewInflate.findViewById(R.id.d4v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        a5Var.f122411e = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ear);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        a5Var.f122421r = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.eap);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        oj.o0(a5Var.o().getPaint(), 0.8f);
        RefreshLoadMoreLayout rlLayout = uniCommentDrawer.getCenterLayout();
        a5Var.getClass();
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        a5Var.f122412f = rlLayout;
        View viewInflate2 = ad.b(mMFragmentActivity).inflate(R.layout.d2r, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        rlLayout.setLoadMoreFooter(viewInflate2);
        RecyclerView recyclerView = rlLayout.getRecyclerView();
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(4);
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(mMFragmentActivity));
        final q3 q3Var = (q3) a5Var.f122410d;
        q3Var.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.uniComments.UniCommentDrawerPresenter$getAdapter$adapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 1) {
                    return new cm2.n0(q3Var, false);
                }
                if (type == 2) {
                    return new cm2.c1(q3Var);
                }
                j42.k.a("MicroMsg.MusicUni.DrawerPresenter", type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, q3Var.f122593f.f122584a, false);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = q3Var;
        wxRecyclerAdapter.f20415n = q3Var;
        recyclerView.setAdapter(wxRecyclerAdapter);
        if (oj.C()) {
            recyclerView.setRecycledViewPool(((to2.d1) d05.z.f207384a.a(mMFragmentActivity).a(to2.d1.class)).f366193m);
        } else {
            recyclerView.setRecycledViewPool(((to2.d1) d05.z.f207384a.a(mMFragmentActivity).a(to2.d1.class)).f366192i);
        }
        recyclerView.f(new v4(a5Var));
        int[] iArr = new int[4];
        iArr[0] = (int) mMFragmentActivity.getResources().getDimension(R.dimen.f36539dj);
        recyclerView.N(new yn2.a(new ColorDrawable(mMFragmentActivity.getResources().getColor(R.color.BW_90)), (int) mMFragmentActivity.getResources().getDimension(R.dimen.f37231x9), iArr, (int) mMFragmentActivity.getResources().getDimension(R.dimen.x_)));
        Object parent = rlLayout.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        a5Var.h().getFooterLayout().addOnLayoutChangeListener(new w4(a5Var, (View) parent));
        FrameLayout footerLayout = uniCommentDrawer.getFooterLayout();
        a5Var.getClass();
        kotlin.jvm.internal.o.g(footerLayout, "footerLayout");
        View viewFindViewById4 = ad.b(mMFragmentActivity).inflate(R.layout.d2k, footerLayout).findViewById(R.id.eat);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        a5Var.f122413g = (UniCommentFooter) viewFindViewById4;
        a5Var.l().setBackClickListener(new x4(z16, a5Var));
        a5Var.l().setSwitchSceneListener(new y4(a5Var));
        a5Var.l().setSelfProfile(a5Var.h().isSelfProfile);
        a5Var.l().setScene(a5Var.h().getSceneForReply());
        a5Var.l().setBanSwitchScene(a5Var.h().getBanSwitch());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.TimelineDrawerBuilder", "drawerFooter.scene " + a5Var.l().getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String(), null);
        a5Var.l().l(false);
        a5Var.l().k(false);
        a5Var.h().setKeyboardHeightObserver(a5Var.l());
        a5Var.h().setFooter(a5Var.l());
        FrameLayout loadingLayout = uniCommentDrawer.getLoadingLayout();
        a5Var.getClass();
        kotlin.jvm.internal.o.g(loadingLayout, "loadingLayout");
        a5Var.f122416m = loadingLayout;
        View viewInflate3 = LayoutInflater.from(mMFragmentActivity).inflate(R.layout.d2q, (ViewGroup) loadingLayout, true);
        View viewFindViewById5 = viewInflate3.findViewById(R.id.c7i);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        a5Var.f122417n = viewFindViewById5;
        View viewFindViewById6 = viewInflate3.findViewById(R.id.f42490kc0);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        a5Var.f122418o = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate3.findViewById(R.id.m2a);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        a5Var.f122419p = viewFindViewById7;
        View viewFindViewById8 = viewInflate3.findViewById(R.id.c7v);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        View viewFindViewById9 = viewInflate3.findViewById(R.id.c7w);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        View view2 = a5Var.f122417n;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        a5Var.q().setVisibility(8);
        View viewR = a5Var.r();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewR, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewR.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewR, "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

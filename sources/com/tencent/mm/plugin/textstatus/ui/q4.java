package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawer;
import com.tencent.mm.plugin.finder.uniComments.TextStatusCommentFooter;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawerSquares;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class q4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f164259d;

    /* renamed from: e */
    public final /* synthetic */ TextStatusCommentTransparentActivity f164260e;

    /* renamed from: f */
    public final /* synthetic */ String f164261f;

    /* renamed from: g */
    public final /* synthetic */ String f164262g;

    /* renamed from: h */
    public final /* synthetic */ boolean f164263h;

    /* renamed from: i */
    public final /* synthetic */ long f164264i;

    public q4(int i16, TextStatusCommentTransparentActivity textStatusCommentTransparentActivity, String str, String str2, boolean z16, long j16) {
        this.f164259d = i16;
        this.f164260e = textStatusCommentTransparentActivity;
        this.f164261f = str;
        this.f164262g = str2;
        this.f164263h = z16;
        this.f164264i = j16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        dz0.l6 l6Var;
        long j16;
        boolean z16;
        String str;
        ?? r36;
        String textStatusId = this.f164262g;
        TextStatusCommentTransparentActivity context = this.f164260e;
        int i16 = this.f164259d;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            db dbVar = TextStatusHalfScreenLikeListUI.f163690m;
            AppCompatActivity context2 = context.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            dbVar.a(context2, textStatusId);
            return;
        }
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        p4 p4Var = new p4(textStatusId, context);
        ((dz0.w6) f5Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        String userName = this.f164261f;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(textStatusId, "textStatusId");
        t44.b bVar = (t44.b) d05.z.f207384a.a(context).a(t44.b.class);
        dz0.l6 l6Var2 = new dz0.l6(p4Var);
        bVar.getClass();
        StringBuilder sb6 = new StringBuilder("onTextStatusCommentClick() called with: refCommentId = ");
        long j17 = this.f164264i;
        sb6.append(j17);
        sb6.append(", userName = ");
        sb6.append(userName);
        sb6.append(", textStatusId = ");
        sb6.append(textStatusId);
        sb6.append(", isExpired = ");
        boolean z17 = this.f164263h;
        sb6.append(z17);
        sb6.append(", closeCallback = ");
        sb6.append(l6Var2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentUIC", sb6.toString(), null);
        if (bVar.f361445d == null) {
            int i17 = com.tencent.mm.plugin.finder.uniComments.b.f122423c;
            AppCompatActivity activity = bVar.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) activity;
            View decorView = bVar.getActivity().getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            mMActivity.getWindow().setSoftInputMode(50);
            com.tencent.mm.plugin.finder.uniComments.b bVar2 = new com.tencent.mm.plugin.finder.uniComments.b(2, false, null, 4, null);
            bVar2.f122425b = mMActivity;
            int i18 = TextStatusCommentDrawer.S;
            com.tencent.mm.plugin.finder.uniComments.a2 a2Var = new com.tencent.mm.plugin.finder.uniComments.a2(new com.tencent.mm.plugin.finder.uniComments.o0(mMActivity));
            TextStatusCommentDrawer textStatusCommentDrawer = new TextStatusCommentDrawer(mMActivity);
            Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int i19 = pointB.x;
            int i26 = pointB.y;
            System.nanoTime();
            boolean z18 = oj.y() || oj.Q() || oj.A();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!z18) {
                if (i26 >= i19) {
                    i19 = i26;
                }
                i26 = i19;
            }
            j16 = j17;
            textStatusCommentDrawer.setTopOffset((int) (i26 * 0.25d));
            Context context3 = textStatusCommentDrawer.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            a2Var.f122403u = context3;
            a2Var.f122397o = textStatusCommentDrawer;
            textStatusCommentDrawer.setSquaresBackgroundResource(R.drawable.b66);
            textStatusCommentDrawer.setEnableClickBackgroundToCloseDrawer(true);
            textStatusCommentDrawer.f200218s.add(a2Var);
            a2Var.e().setScene(2);
            a2Var.e().setSelfProfile(a2Var.e().getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() == 1);
            com.tencent.mm.plugin.finder.uniComments.d dVar = a2Var.f122389d;
            com.tencent.mm.plugin.finder.uniComments.o0 o0Var = dVar instanceof com.tencent.mm.plugin.finder.uniComments.o0 ? (com.tencent.mm.plugin.finder.uniComments.o0) dVar : null;
            if (o0Var != null) {
                o0Var.f122549g = 70;
            }
            kotlin.jvm.internal.o.e(dVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawerPresenter");
            ((com.tencent.mm.plugin.finder.uniComments.o0) dVar).f122564y = false;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawer", "[initView] bottomMargin= " + nk.g(mMActivity), null);
            ((FrameLayout) decorView).addView(textStatusCommentDrawer, layoutParams);
            FrameLayout headerLayout = textStatusCommentDrawer.getHeaderLayout();
            kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
            a2Var.f122398p = headerLayout;
            View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.cyr, headerLayout);
            View viewFindViewById = viewInflate.findViewById(R.id.d4v);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            a2Var.f122393h = (TextView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id.d4u);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            a2Var.f122394i = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id.ear);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            a2Var.f122404v = viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(R.id.eap);
            kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
            a2Var.f122392g = (ViewGroup) viewInflate.findViewById(R.id.iiy);
            TextView textView = a2Var.f122393h;
            if (textView == null) {
                kotlin.jvm.internal.o.o("headerTitleTv");
                throw null;
            }
            oj.o0(textView.getPaint(), 0.8f);
            View viewFindViewById5 = viewInflate.findViewById(R.id.byz);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setOnClickListener(new com.tencent.mm.plugin.finder.uniComments.x1(a2Var));
            }
            if (viewFindViewById5 != null) {
                TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares = a2Var.e().f200210h;
                if (!textStatusRecyclerViewDrawerSquares.getIgnoreInterceptViewList().contains(viewFindViewById5)) {
                    textStatusRecyclerViewDrawerSquares.getIgnoreInterceptViewList().add(viewFindViewById5);
                }
            }
            RefreshLoadMoreLayout rlLayout = textStatusCommentDrawer.getCenterLayout();
            kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
            a2Var.f122395m = rlLayout;
            View viewInflate2 = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.czr, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            rlLayout.setLoadMoreFooter(viewInflate2);
            rlLayout.setBackgroundColor(is4.a.d(mMActivity, R.color.b));
            RecyclerView recyclerView = rlLayout.getRecyclerView();
            recyclerView.setItemAnimator(null);
            recyclerView.setHasFixedSize(true);
            recyclerView.setItemViewCacheSize(4);
            androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                z16 = z17;
            } else {
                z16 = z17;
                itemAnimator.f7812f = 0L;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity));
            recyclerView.setAdapter(((com.tencent.mm.plugin.finder.uniComments.o0) dVar).d(mMActivity));
            int dimensionPixelSize = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dv);
            recyclerView.setPadding(dimensionPixelSize, recyclerView.getPaddingTop(), dimensionPixelSize, recyclerView.getPaddingBottom());
            if (oj.C()) {
                recyclerView.setRecycledViewPool(a2Var.f122391f);
            } else {
                recyclerView.setRecycledViewPool(a2Var.f122390e);
            }
            recyclerView.f(new com.tencent.mm.plugin.finder.uniComments.t1(a2Var, mMActivity));
            int[] iArr = new int[4];
            iArr[0] = (int) mMActivity.getResources().getDimension(R.dimen.dj);
            str = "MicroMsg.TextStatus.TextStatusCommentDrawer";
            l6Var = l6Var2;
            recyclerView.N(new yn2.a(new ColorDrawable(mMActivity.getResources().getColor(R.color.BW_90)), (int) mMActivity.getResources().getDimension(R.dimen.x9), iArr, (int) mMActivity.getResources().getDimension(R.dimen.x_)));
            Object parent = rlLayout.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            a2Var.e().getFooterLayout().addOnLayoutChangeListener(new com.tencent.mm.plugin.finder.uniComments.u1(a2Var, (View) parent));
            FrameLayout footerLayout = textStatusCommentDrawer.getFooterLayout();
            kotlin.jvm.internal.o.g(footerLayout, "footerLayout");
            View viewFindViewById6 = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.cyq, footerLayout).findViewById(R.id.eat);
            kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
            a2Var.f122396n = (TextStatusCommentFooter) viewFindViewById6;
            a2Var.f().setBackClickListener(new com.tencent.mm.plugin.finder.uniComments.v1(a2Var));
            a2Var.f().setSwitchSceneListener(new com.tencent.mm.plugin.finder.uniComments.w1(a2Var));
            a2Var.f().setSelfProfile(a2Var.e().isSelfProfile);
            a2Var.f().setScene(a2Var.e().getSceneForReply());
            a2Var.f().setBanSwitchScene(a2Var.e().getBanSwitch());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusTimelineDrawerBuilder", "drawerFooter.scene " + a2Var.f().getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String(), null);
            a2Var.f().l(false);
            a2Var.f().k(false);
            a2Var.e().setKeyboardHeightObserver(a2Var.f());
            a2Var.e().setFooter(a2Var.f());
            FrameLayout loadingLayout = textStatusCommentDrawer.getLoadingLayout();
            kotlin.jvm.internal.o.g(loadingLayout, "loadingLayout");
            a2Var.f122399q = loadingLayout;
            View viewInflate3 = LayoutInflater.from(mMActivity).inflate(R.layout.cyx, (ViewGroup) loadingLayout, true);
            View viewFindViewById7 = viewInflate3.findViewById(R.id.c7i);
            kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
            a2Var.f122400r = viewFindViewById7;
            View viewFindViewById8 = viewInflate3.findViewById(R.id.kc0);
            kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
            a2Var.f122401s = viewFindViewById8;
            View viewFindViewById9 = viewInflate3.findViewById(R.id.m2a);
            kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
            a2Var.f122402t = viewFindViewById9;
            View view = a2Var.f122400r;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewI = a2Var.i();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewI, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewI, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewJ = a2Var.j();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewJ, arrayList3.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewJ.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewJ, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            bVar2.f122424a = textStatusCommentDrawer;
            bVar.f361445d = bVar2;
        } else {
            l6Var = l6Var2;
            j16 = j17;
            z16 = z17;
            str = "MicroMsg.TextStatus.TextStatusCommentDrawer";
        }
        com.tencent.mm.plugin.finder.uniComments.b bVar3 = bVar.f361445d;
        if (bVar3 != null) {
            em2.a aVar = new em2.a("", textStatusId, userName, z16);
            int i27 = com.tencent.mm.plugin.finder.uniComments.b.f122423c;
            TextStatusCommentDrawer textStatusCommentDrawer2 = bVar3.f122424a;
            if (textStatusCommentDrawer2 != null) {
                textStatusCommentDrawer2.setOnCloseDrawerCallback(l6Var);
            }
            TextStatusCommentDrawer textStatusCommentDrawer3 = bVar3.f122424a;
            if (textStatusCommentDrawer3 != 0) {
                int i28 = TextStatusCommentDrawer.S;
                textStatusCommentDrawer3.isOnlyShowDesc = false;
                textStatusCommentDrawer3.showFooter = true;
                if (aVar.f222075c) {
                    textStatusCommentDrawer3.showFooter = false;
                }
                textStatusCommentDrawer3.closeComment = false;
                textStatusCommentDrawer3.oldVersion = false;
                textStatusCommentDrawer3.banSwitch = false;
                textStatusCommentDrawer3.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String = 0;
                TextStatusCommentFooter textStatusCommentFooter = textStatusCommentDrawer3.footer;
                if (textStatusCommentFooter != null) {
                    textStatusCommentFooter.setBanSwitchScene(false);
                }
                TextStatusCommentFooter textStatusCommentFooter2 = textStatusCommentDrawer3.footer;
                if (textStatusCommentFooter2 != null) {
                    com.tencent.mm.storage.y2 y2Var = TextStatusCommentFooter.N;
                    r36 = 1;
                    textStatusCommentFooter2.l(true);
                } else {
                    r36 = 1;
                }
                a20 a20Var = a20.f118939a;
                if (a20Var.Y0() > 0) {
                    a20Var.u1(a20Var.Y0() - r36);
                }
                textStatusCommentDrawer3.k(r36);
                if (textStatusCommentDrawer3.getVisibility() == 0) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "openDrawer: username=" + aVar.f222074b + ", statusId=" + aVar.f222073a, null);
                textStatusCommentDrawer3.feedObj = aVar;
                long j18 = j16;
                textStatusCommentDrawer3.refCommentId = j18;
                textStatusCommentDrawer3.isSingleMode = false;
                textStatusCommentDrawer3.replyCommentObj = null;
                textStatusCommentDrawer3.blinkRefComment = true;
                boolean z19 = j18 == 0;
                TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares2 = textStatusCommentDrawer3.f200210h;
                com.tencent.mm.sdk.platformtools.m2.j("DrawerSquares", "[openDrawer] isOpening=" + textStatusRecyclerViewDrawerSquares2.isOpening + ", canCloseDrawerWhenStop=" + z19, null);
                if (textStatusRecyclerViewDrawerSquares2.isOpening) {
                    return;
                }
                textStatusRecyclerViewDrawerSquares2.setCanCloseDrawerWhenStop(z19);
                com.tencent.mm.ui.tools.z3 z3Var = textStatusRecyclerViewDrawerSquares2.f200233o;
                if (z3Var != null) {
                    z3Var.f197543b = textStatusRecyclerViewDrawerSquares2;
                }
                w65.r rVar = textStatusRecyclerViewDrawerSquares2.onOpenDrawerListener;
                if (rVar != null) {
                    rVar.c(true, true, 0);
                }
                textStatusRecyclerViewDrawerSquares2.isOpening = true;
                if (textStatusRecyclerViewDrawerSquares2.getHeight() <= 0.0f) {
                    textStatusRecyclerViewDrawerSquares2.f200235q = new w65.b0(textStatusRecyclerViewDrawerSquares2, 0);
                } else {
                    textStatusRecyclerViewDrawerSquares2.setTranslationY(textStatusRecyclerViewDrawerSquares2.getHeight());
                    ((w65.y) textStatusRecyclerViewDrawerSquares2.f200236r).invoke(new w65.c0(textStatusRecyclerViewDrawerSquares2));
                }
                textStatusRecyclerViewDrawerSquares2.setVisibility(0);
            }
        }
    }
}

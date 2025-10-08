package tn2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.finder.view.kk;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.view.t4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import pp2.ia;
import to2.d1;

/* loaded from: classes2.dex */
public class n implements t4, w65.d {
    public WeImageView A;
    public View B;
    public kk C;
    public View D;
    public boolean E;

    /* renamed from: d */
    public final CommentDrawerContract.NPresenter f366020d;

    /* renamed from: e */
    public boolean f366021e;

    /* renamed from: f */
    public TextView f366022f;

    /* renamed from: g */
    public WeImageView f366023g;

    /* renamed from: h */
    public View f366024h;

    /* renamed from: i */
    public ViewGroup f366025i;

    /* renamed from: m */
    public ViewGroup f366026m;

    /* renamed from: n */
    public RefreshLoadMoreLayout f366027n;

    /* renamed from: o */
    public FinderCommentFooter f366028o;

    /* renamed from: p */
    public FinderCommentDrawer f366029p;

    /* renamed from: q */
    public FrameLayout f366030q;

    /* renamed from: r */
    public View f366031r;

    /* renamed from: s */
    public FrameLayout f366032s;

    /* renamed from: t */
    public View f366033t;

    /* renamed from: u */
    public TextView f366034u;

    /* renamed from: v */
    public View f366035v;

    /* renamed from: w */
    public Context f366036w;

    /* renamed from: x */
    public View f366037x;

    /* renamed from: y */
    public TextView f366038y;

    /* renamed from: z */
    public View f366039z;

    public n(CommentDrawerContract.NPresenter presenter) {
        o.g(presenter, "presenter");
        this.f366020d = presenter;
    }

    public final void A(boolean z16) {
        View view = this.D;
        View viewFindViewById = view != null ? view.findViewById(R.id.tm6) : null;
        if (viewFindViewById == null) {
            return;
        }
        View view2 = this.D;
        View viewFindViewById2 = view2 != null ? view2.findViewById(R.id.hk9) : null;
        if (viewFindViewById2 == null) {
            return;
        }
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLastViewedAnchorLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLastViewedAnchorLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLastViewedAnchorLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLastViewedAnchorLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLastViewedAnchorLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLastViewedAnchorLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLastViewedAnchorLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLastViewedAnchorLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void B() {
        if (((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            m2.j("Finder.TimelineDrawerBuilder", "showLoading return for teen mode.", null);
            return;
        }
        p().setVisibility(0);
        View view = this.f366033t;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        q().setVisibility(8);
        View viewR = r();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewR, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewR.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewR, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.D;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C() {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tn2.n.C():void");
    }

    @Override // w65.d
    public void a(float f16) {
        if (k().isSingleMode && n().getFooterMode() == 2) {
            ((MMFragmentActivity) l()).hideVKB();
        }
        float fB = f16 / (is4.a.b(l(), 56) / (k().getHeight() - k().getTopOffset()));
        float f17 = (fB - 0.5f) * 2.0f;
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        if (fB > 1.0f) {
            fB = 1.0f;
        }
        float f18 = 0.0f < fB ? fB : 0.0f;
        int iB = is4.a.b(l(), 16);
        int iB2 = is4.a.b(l(), 4);
        View view = this.f366039z;
        if (view == null) {
            o.o("headerLine");
            throw null;
        }
        if (view == null) {
            o.o("headerLine");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) (iB2 + (f18 * (iB - iB2)));
        view.setLayoutParams(layoutParams);
        WeImageView weImageView = this.A;
        if (weImageView != null) {
            weImageView.setAlpha(f17);
        } else {
            o.o("headerArrow");
            throw null;
        }
    }

    @Override // w65.d
    public void b() {
        this.f366020d.onDetach();
        k().t(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        if (!this.f366021e) {
            m2.s("Finder.TimelineDrawerBuilder", "[onDrawerOpen] isOpen=" + z16 + " isBegin=" + z17 + " is nerver build before.", null);
            return;
        }
        if (z16 && z17) {
            z();
            CommentDrawerContract.NPresenter nPresenter = this.f366020d;
            FinderCommentDrawer finderCommentDrawerK = k();
            FinderItem feedObj = k().getFeedObj();
            o.d(feedObj);
            nPresenter.Q(finderCommentDrawerK, this, feedObj, k().getOnCloseDrawerCallback(), k().getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String(), k().isSingleMode, k().getRefCommentId(), k().getReplyCommentObj(), k().getUseCache(), k().getBlinkRefComment(), k().getBlinkDuration(), k().getCloseComment(), k().getOldVersion(), k().isOnlyShowDesc, i16);
        } else if (!z16 && z17) {
            this.f366020d.onDetach();
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.t4
    public void g(Context context, FrameLayout headerLayout, boolean z16) {
        o.g(context, "context");
        o.g(headerLayout, "headerLayout");
        this.f366030q = headerLayout;
        View viewInflate = z16 ? ad.b(context).inflate(R.layout.zu, headerLayout) : ad.b(context).inflate(R.layout.zt, headerLayout);
        View viewFindViewById = viewInflate.findViewById(R.id.d4v);
        o.f(viewFindViewById, "findViewById(...)");
        this.f366022f = (TextView) viewFindViewById;
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.ss9);
        if (weImageView != null) {
            Object tag = weImageView.getTag();
            Boolean bool = Boolean.TRUE;
            if (!o.b(tag, bool)) {
                weImageView.setTag(bool);
                weImageView.post(new h12.a(weImageView));
            }
        } else {
            weImageView = null;
        }
        this.f366023g = weImageView;
        this.f366024h = viewInflate.findViewById(R.id.ss_);
        View viewFindViewById2 = viewInflate.findViewById(R.id.ear);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f366037x = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.eap);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f366038y = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.gy1);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f366039z = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.gxz);
        o.f(viewFindViewById5, "findViewById(...)");
        this.A = (WeImageView) viewFindViewById5;
        this.f366025i = (ViewGroup) viewInflate.findViewById(R.id.sb3);
        this.f366026m = (ViewGroup) viewInflate.findViewById(R.id.u1c);
        TextView textView = this.f366022f;
        if (textView != null) {
            oj.o0(textView.getPaint(), 0.8f);
        } else {
            o.o("headerTitleTv");
            throw null;
        }
    }

    public final void h(boolean z16) {
        if (k().isOnlyShowDesc) {
            s().setEnableRefresh(false);
            return;
        }
        if (!z16) {
            s().setEnableRefresh(false);
            return;
        }
        s().setEnableRefresh(true);
        if (s().getRefreshHeader() == null) {
            bv4.m mVarC = n0.c(ap.i.class);
            o.f(mVarC, "getService(...)");
            if (!((Boolean) a20.f118939a.F().p()).booleanValue()) {
                RefreshLoadMoreLayout refreshLoadMoreLayoutS = s();
                View viewInflate = ad.b(l()).inflate(R.layout.cdl, (ViewGroup) null);
                o.f(viewInflate, "inflate(...)");
                refreshLoadMoreLayoutS.setRefreshHeaderView(viewInflate);
                return;
            }
            int dimension = (int) l().getResources().getDimension(R.dimen.dj);
            RefreshLoadMoreLayout refreshLoadMoreLayoutS2 = s();
            View view = new View(l());
            view.setMinimumHeight(dimension);
            refreshLoadMoreLayoutS2.setRefreshHeaderView(view);
        }
    }

    public final FinderCommentDrawer k() {
        FinderCommentDrawer finderCommentDrawer = this.f366029p;
        if (finderCommentDrawer != null) {
            return finderCommentDrawer;
        }
        o.o("commentDrawer");
        throw null;
    }

    public final Context l() {
        Context context = this.f366036w;
        if (context != null) {
            return context;
        }
        o.o("context");
        throw null;
    }

    public final FinderCommentFooter n() {
        FinderCommentFooter finderCommentFooter = this.f366028o;
        if (finderCommentFooter != null) {
            return finderCommentFooter;
        }
        o.o("drawerFooter");
        throw null;
    }

    public final FrameLayout o() {
        FrameLayout frameLayout = this.f366030q;
        if (frameLayout != null) {
            return frameLayout;
        }
        o.o("headerLayout");
        throw null;
    }

    public final FrameLayout p() {
        FrameLayout frameLayout = this.f366032s;
        if (frameLayout != null) {
            return frameLayout;
        }
        o.o("loadingLayout");
        throw null;
    }

    public final TextView q() {
        TextView textView = this.f366034u;
        if (textView != null) {
            return textView;
        }
        o.o("nothingView");
        throw null;
    }

    public final View r() {
        View view = this.f366035v;
        if (view != null) {
            return view;
        }
        o.o("retryView");
        throw null;
    }

    public final RefreshLoadMoreLayout s() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f366027n;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        o.o("rlLayout");
        throw null;
    }

    public final void t() {
        View view = this.D;
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        this.D = null;
        this.E = false;
    }

    public final void u() {
        p().setVisibility(8);
        r().setOnClickListener(null);
        View view = this.D;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "hideLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "hideLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void v(Context context, RefreshLoadMoreLayout rlLayout) {
        o.g(context, "context");
        o.g(rlLayout, "rlLayout");
        this.f366021e = true;
        this.f366027n = rlLayout;
        View viewInflate = ad.b(context).inflate(R.layout.bs5, (ViewGroup) null);
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(viewInflate.getPaddingLeft(), viewInflate.getPaddingTop(), viewInflate.getPaddingRight(), 0);
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = (int) context.getResources().getDimension(R.dimen.dp);
        }
        if (viewInflate != null) {
            rlLayout.setLoadMoreFooter(viewInflate);
        }
        RecyclerView recyclerView = rlLayout.getRecyclerView();
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(4);
        k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(context);
        finderLinearLayoutManager.f124616z = -1;
        finderLinearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        CommentDrawerContract.NPresenter nPresenter = this.f366020d;
        recyclerView.setAdapter(nPresenter.a(context));
        if (oj.C()) {
            recyclerView.setRecycledViewPool(((d1) z.f207384a.a((MMFragmentActivity) context).a(d1.class)).f366193m);
        } else {
            recyclerView.setRecycledViewPool(((d1) z.f207384a.a((MMFragmentActivity) context).a(d1.class)).f366192i);
        }
        recyclerView.f(new h(context, this));
        androidx.recyclerview.widget.m2 m2VarB = nPresenter.b(context);
        if (m2VarB != null) {
            recyclerView.N(m2VarB);
        }
        Object parent = rlLayout.getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.View");
        k().getFooterLayout().addOnLayoutChangeListener(new i(this, (View) parent));
    }

    public void w(Context context, FrameLayout footerLayout, boolean z16) throws Resources.NotFoundException {
        o.g(context, "context");
        o.g(footerLayout, "footerLayout");
        View viewInflate = ad.b(context).inflate(R.layout.zs, footerLayout);
        footerLayout.setBackgroundResource(R.color.a9e);
        View viewFindViewById = viewInflate.findViewById(R.id.eat);
        o.f(viewFindViewById, "findViewById(...)");
        this.f366028o = (FinderCommentFooter) viewFindViewById;
        n().setSwitchSceneListener(new j(this));
        n().setBanSwitchScene(k().getBanSwitch());
        m2.j("Finder.TimelineDrawerBuilder", "drawerFooter.scene " + n().getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String(), null);
        n().C(false);
        FinderCommentFooter.y(n(), false, false, 2, null);
        k().setKeyboardHeightObserver(n());
        k().setFooter(n());
    }

    public void x(Context context, FrameLayout loadingLayout) {
        o.g(context, "context");
        o.g(loadingLayout, "loadingLayout");
        this.f366032s = loadingLayout;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.afd, (ViewGroup) loadingLayout, true);
        View viewFindViewById = viewInflate.findViewById(R.id.c7i);
        o.f(viewFindViewById, "findViewById(...)");
        this.f366033t = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.kc0);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f366034u = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.m2a);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f366035v = viewFindViewById3;
        View view = this.f366033t;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        q().setVisibility(8);
        View viewR = r();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewR, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewR.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewR, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void y(RecyclerViewDrawer drawer) {
        o.g(drawer, "drawer");
        Context context = drawer.getContext();
        o.f(context, "getContext(...)");
        this.f366036w = context;
        drawer.setId(R.id.ean);
        this.f366029p = (FinderCommentDrawer) drawer;
        drawer.setSquaresBackgroundResource(R.drawable.xo);
        drawer.setEnableClickBackgroundToCloseDrawer(true);
        drawer.h(this);
    }

    public final void z() {
        if (k().getShowFooter()) {
            n().setVisibility(0);
            View viewFindViewById = o().findViewById(R.id.eal);
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "refreshCommentOpen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "refreshCommentOpen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        m2.j("Finder.TimelineDrawerBuilder", "CommentInvisibleDebug commentDrawer.showFooter=" + k().getShowFooter() + " drawerFooter.visibility = View.GONE", null);
        n().setVisibility(8);
        if (!k().getCloseComment()) {
            View viewFindViewById2 = o().findViewById(R.id.eal);
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "refreshCommentOpen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "refreshCommentOpen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById3 = o().findViewById(R.id.eal);
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        q().setVisibility(8);
        View viewR = r();
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewR, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewR.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewR, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        p().setVisibility(0);
    }
}

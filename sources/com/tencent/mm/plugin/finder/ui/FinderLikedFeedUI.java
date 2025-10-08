package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderLikedFeedUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderFeedDetailUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLikedFeedUI extends MMFinderFeedDetailUI {
    public static final /* synthetic */ int B = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f120919r;

    /* renamed from: v, reason: collision with root package name */
    public FinderLikedFeedContract.LikedTimelinePresenter f120923v;

    /* renamed from: w, reason: collision with root package name */
    public FinderLikedFeedContract.LikedTimelineViewCallback f120924w;

    /* renamed from: x, reason: collision with root package name */
    public RefreshLoadMoreLayout f120925x;

    /* renamed from: y, reason: collision with root package name */
    public FinderLikeDrawer f120926y;

    /* renamed from: q, reason: collision with root package name */
    public final String f120918q = "Finder.FinderLikedFeedUI";

    /* renamed from: s, reason: collision with root package name */
    public String f120920s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f120921t = "";

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f120922u = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f120927z = oh5.h.a(new t7(this));
    public final r7 A = new r7();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    public final y32.o T6() {
        return (y32.o) ((oh5.n) this.f120927z).getValue();
    }

    public final void U6() {
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f120923v;
        if (likedTimelinePresenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.view.s4 s4VarC2 = likedTimelinePresenter.c2();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.viewmodel.component.z7 z7Var = (com.tencent.mm.plugin.finder.viewmodel.component.z7) zVar.a(context).e(com.tencent.mm.plugin.finder.viewmodel.component.z7.class);
        if (z7Var != null && z7Var.B3()) {
            return;
        }
        if (s4VarC2 != null && s4VarC2.b()) {
            s4VarC2.a();
            return;
        }
        FinderLikeDrawer finderLikeDrawer = this.f120926y;
        if (finderLikeDrawer == null) {
            kotlin.jvm.internal.o.o("friendLikeDrawer");
            throw null;
        }
        if (finderLikeDrawer.q()) {
            FinderLikeDrawer finderLikeDrawer2 = this.f120926y;
            if (finderLikeDrawer2 != null) {
                finderLikeDrawer2.u();
                return;
            } else {
                kotlin.jvm.internal.o.o("friendLikeDrawer");
                throw null;
            }
        }
        androidx.lifecycle.c1 c1VarA = zVar.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        if (((com.tencent.mm.plugin.finder.viewmodel.component.pg) c1VarA).C3(false)) {
            return;
        }
        finish();
    }

    public final void V6() {
        if (!com.tencent.mm.ui.oj.y()) {
            T6().f429274l.setVisibility(8);
            T6().f429273k.setVisibility(8);
            T6().f429269g.setVisibility(8);
            return;
        }
        T6().f429274l.setVisibility(0);
        T6().f429273k.setVisibility(0);
        T6().f429269g.setVisibility(4);
        if (com.tencent.mm.ui.oj.t0()) {
            if (com.tencent.mm.ui.ui.b(this)) {
                T6().f429275m.setImageResource(R.raw.icons_outlined_merge);
            } else {
                T6().f429275m.setImageResource(R.raw.icons_outlined_sperated);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.akz;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{j70.class, FinderSpeedControlUIC.class, qy.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, f73.n.class, dj2.h.class, xo2.f.class, com.tencent.mm.plugin.finder.viewmodel.component.di.class, FinderBulletUIC.class, com.tencent.mm.plugin.finder.viewmodel.component.pg.class, com.tencent.mm.plugin.finder.viewmodel.component.y7.class, com.tencent.mm.plugin.finder.viewmodel.component.z7.class, com.tencent.mm.plugin.finder.viewmodel.component.ni.class, com.tencent.mm.plugin.finder.viewmodel.component.f4.class, mw.class, com.tencent.mm.plugin.finder.viewmodel.component.jf.class});
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int dimension = (int) getResources().getDimension(R.dimen.f36506cn);
        String string = getContext().getString(R.string.eqs);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        setMMTitle(j42.q0.i(string, context, '#', R.raw.icons_filled_channels_like_bold, R.color.FG_0, dimension, dimension));
        View viewFindViewById = findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120925x = (RefreshLoadMoreLayout) viewFindViewById;
        setBackBtn(new q7(this));
        getIntent().getLongExtra("KEY_CACHE_ID", 0L);
        getIntent().getIntExtra("KEY_CLICK_FEED_POSITION", 0);
        com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Window window = getContext().getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        this.f120926y = pbVar.a(context2, window, 1, false);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f120925x;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.bs8, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout.setLoadMoreFooter(viewInflate);
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = new FinderLikedFeedContract.LikedTimelinePresenter(this, this.f120920s, this.f120921t, this.f120922u);
        this.f120923v = likedTimelinePresenter;
        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = new FinderLikedFeedContract.LikedTimelineViewCallback(this, likedTimelinePresenter);
        this.f120924w = likedTimelineViewCallback;
        likedTimelineViewCallback.b();
        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback2 = this.f120924w;
        if (likedTimelineViewCallback2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        Dispatcher.register$default(likedTimelineViewCallback2.f115785e.f115729g, likedTimelineViewCallback2.a(), false, 2, null);
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter2 = this.f120923v;
        if (likedTimelinePresenter2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback3 = this.f120924w;
        if (likedTimelineViewCallback3 != null) {
            likedTimelinePresenter2.c(likedTimelineViewCallback3);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        U6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        V6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        qq1.c cVar = qq1.c.FinderLikedFeedUI;
        ((kq1.a) vVar).Ld(this, cVar);
        this.f120919r = nt0.w1.s();
        String stringExtra = getIntent().getStringExtra("KEY_FAV_QUERY");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f120920s = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_REQUEST_ID");
        this.f120921t = stringExtra2 != null ? stringExtra2 : "";
        LinkedList linkedList = this.f120922u;
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_TAGS");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        linkedList.addAll(stringArrayListExtra);
        com.tencent.mm.sdk.platformtools.m2.j(this.f120918q, "username %s", this.f120919r);
        initView();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1024 | 256);
        getWindow().setStatusBarColor(0);
        getController().W0(this, getResources().getColor(R.color.a9e));
        com.tencent.mm.ui.t0.a(this, false);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(getContext());
        View bodyView = getBodyView();
        kotlin.jvm.internal.o.e(bodyView, "null cannot be cast to non-null type android.view.ViewGroup");
        layoutInflaterB.inflate(R.layout.aj9, (ViewGroup) bodyView, true);
        T6().f429268f.setPadding(0, com.tencent.mm.ui.nk.h(this), 0, 0);
        T6().f429264b.setOnClickListener(new m7(this));
        V6();
        T6().f429274l.setOnClickListener(new p7(this));
        T6().f429266d.setVisibility(8);
        com.tencent.mm.ui.oj.f0(getWindow(), false);
        com.tencent.mm.ui.oj.e0(getWindow(), false);
        setNavigationbarColor(getResources().getColor(R.color.f35550f3));
        T6().f429268f.setVisibility(0);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f120925x;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.setBackgroundColor(getResources().getColor(R.color.f35990rk));
        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f120924w;
        if (likedTimelineViewCallback == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        likedTimelineViewCallback.getRecyclerView().f(this.A);
        WeImageView weImageView = (WeImageView) findViewById(R.id.f40037aa4);
        if (weImageView != null) {
            weImageView.setIconColor(getResources().getColor(R.color.f36081u4));
        }
        FrameLayout frameLayout = T6().f429265c;
        frameLayout.setVisibility(0);
        frameLayout.setOnClickListener(new s7(this));
        ((TextView) findViewById(R.id.f40819dg3)).setText(getString(R.string.ezk));
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f120923v;
        if (likedTimelinePresenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        pgVar.f127399n = likedTimelinePresenter.f115729g;
        pgVar.I3(getIntent().getExtras());
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, cVar)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f120924w;
        if (likedTimelineViewCallback == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        likedTimelineViewCallback.getRecyclerView().U0(this.A);
        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback2 = this.f120924w;
        if (likedTimelineViewCallback2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = likedTimelineViewCallback2.f115785e;
        likedTimelinePresenter.f115729g.unregister(likedTimelineViewCallback2.a());
        likedTimelinePresenter.onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f120924w;
        if (likedTimelineViewCallback != null) {
            pp2.qa.K3(qaVar, likedTimelineViewCallback.getRecyclerView(), yc2.u1.f434587g, "2", yc2.w.f434644f, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f120924w;
        if (likedTimelineViewCallback != null) {
            pp2.qa.K3(qaVar, likedTimelineViewCallback.getRecyclerView(), yc2.u1.f434587g, "2", yc2.w.f434643e, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f120923v;
        if (likedTimelinePresenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        BaseFinderFeedLoader baseFinderFeedLoader = likedTimelinePresenter.f115729g;
        Intent intent = getIntent();
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter2 = this.f120923v;
        if (likedTimelinePresenter2 != null) {
            BaseFeedLoader.saveCache$default(baseFinderFeedLoader, intent, likedTimelinePresenter2.f115729g.getInitPos(), null, 4, null);
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }
}

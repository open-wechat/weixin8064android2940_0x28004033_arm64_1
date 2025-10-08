package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderPagerView;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\b\b\u0002\u0010\u0006*\u00020\u00052\u00020\u0007B\u0007\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedSupportSlideUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "M", "Lcom/tencent/mm/plugin/finder/feed/mi;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tencent/mm/plugin/finder/feed/ji;", "P", "Lcom/tencent/mm/plugin/finder/ui/slideprofile/FinderHomeSlideProfileUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderLoaderFeedSupportSlideUI<M extends BaseFinderFeedLoader, V extends com.tencent.mm.plugin.finder.feed.mi, P extends com.tencent.mm.plugin.finder.feed.ji> extends FinderHomeSlideProfileUI {

    /* renamed from: y */
    public static final /* synthetic */ int f103669y = 0;

    /* renamed from: v */
    public final oh5.g f103670v = oh5.h.a(new td(this));

    /* renamed from: w */
    public final oh5.g f103671w = oh5.h.a(new rd(this));

    /* renamed from: x */
    public final oh5.g f103672x = oh5.h.a(new qd(this));

    @Override // com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI
    public void Z6(boolean z16) {
        c75.s0 s0Var;
        FinderVideoLayout finderVideoLayout;
        xm2.k9 videoCore;
        FinderVideoLayout finderVideoLayout2;
        xm2.k9 videoCore2;
        d05.u uVar = d05.u.f207372a;
        if (z16) {
            RecyclerView recyclerView = g7().getRecyclerView();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(((LinearLayoutManager) layoutManager).w());
                s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
                if (s0Var != null && (finderVideoLayout2 = (FinderVideoLayout) s0Var.n(R.id.e_k)) != null && (videoCore2 = finderVideoLayout2.getVideoCore()) != null) {
                    AppCompatActivity context = getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    videoCore2.e(context);
                }
            } else {
                ((FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class)).S3(this);
                AppCompatActivity context2 = getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                ((tf2.v) uVar.c(context2).a(tf2.v.class)).G3();
            }
            j7(true);
            return;
        }
        RecyclerView recyclerView2 = g7().getRecyclerView();
        RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        if (layoutManager2 instanceof LinearLayoutManager) {
            androidx.recyclerview.widget.h3 h3VarO02 = recyclerView2.o0(((LinearLayoutManager) layoutManager2).w());
            s0Var = h3VarO02 instanceof c75.s0 ? (c75.s0) h3VarO02 : null;
            if (s0Var != null && (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) != null && (videoCore = finderVideoLayout.getVideoCore()) != null) {
                AppCompatActivity context3 = getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                videoCore.c(context3);
            }
        } else {
            ((FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class)).P3(this);
            AppCompatActivity context4 = getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            ((tf2.v) uVar.c(context4).a(tf2.v.class)).F3();
        }
        j7(false);
    }

    public final boolean b7() {
        return (com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A()) && com.tencent.mm.ui.oj.s0() && com.tencent.mm.ui.oj.N(getTaskId());
    }

    public final TextView c7() {
        return (TextView) ((oh5.n) this.f103671w).getValue();
    }

    public abstract BaseFinderFeedLoader d7();

    public abstract com.tencent.mm.plugin.finder.feed.ji e7();

    public final y32.o f7() {
        return (y32.o) ((oh5.n) this.f103670v).getValue();
    }

    public abstract com.tencent.mm.plugin.finder.feed.mi g7();

    public abstract void h7();

    public boolean i7() {
        if (!b7()) {
            ((xo2.f) d05.z.f207384a.a(this).a(xo2.f.class)).getClass();
            if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSetB = ph5.p1.b(com.tencent.mm.plugin.finder.viewmodel.component.di.class, FinderBulletUIC.class, FinderSpeedControlUIC.class, qy.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, f73.n.class, dj2.h.class, com.tencent.mm.plugin.finder.viewmodel.component.f4.class, com.tencent.mm.plugin.finder.viewmodel.component.ni.class, com.tencent.mm.plugin.finder.viewmodel.component.y7.class, mw.class, com.tencent.mm.plugin.finder.viewmodel.component.jf.class);
        if (this instanceof FinderTopicTimelineUI) {
            hashSetB.add(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        }
        return hashSetB;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    public final void j7(boolean z16) {
        RecyclerView recyclerView = g7().getRecyclerView();
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            androidx.recyclerview.widget.h3 h3VarL0 = recyclerView.l0(recyclerView.getChildAt(i16));
            if (h3VarL0 != null && (h3VarL0 instanceof c75.s0)) {
                c75.s0 s0Var = (c75.s0) h3VarL0;
                Object obj = s0Var.f20435i;
                if ((obj instanceof BaseFinderFeed) && ((BaseFinderFeed) obj).getFeedObject().getMediaType() == 2) {
                    FinderImageBanner finderImageBanner = (FinderImageBanner) s0Var.n(R.id.fs3);
                    if (z16) {
                        finderImageBanner.k();
                    } else {
                        finderImageBanner.l();
                    }
                }
            }
        }
    }

    public void k7() {
        if (b7()) {
            f7().f429274l.setVisibility(0);
        } else {
            f7().f429274l.setVisibility(8);
        }
        if (i7()) {
            f7().f429273k.setVisibility(0);
        } else {
            f7().f429273k.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        FinderVideoLayout finderVideoLayout;
        super.onActivityResult(i16, i17, intent);
        if (-1 == i17 && i16 == 101) {
            RecyclerView recyclerView = g7().getRecyclerView();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(((LinearLayoutManager) layoutManager).w());
                c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
                if (s0Var == null || (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) == null) {
                    return;
                }
                long longExtra = intent != null ? intent.getLongExtra("KEY_CACHE_OBJECT_ID", -1L) : -1L;
                long longExtra2 = intent != null ? intent.getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", -1L) : -1L;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLoaderFeedUI", "[onActivityResult] feedId=" + ah0.v.t(longExtra) + " seekTime=" + longExtra2, null);
                if (longExtra2 != -1) {
                    FinderVideoLayout.Z(finderVideoLayout, longExtra2, 0, 0.0f, false, null, 30, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0046  */
    @Override // com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            r2 = this;
            boolean r0 = r2.W6()
            if (r0 == 0) goto L7
            return
        L7:
            java.util.HashSet r0 = r2.getUiComponents()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            com.tencent.mm.ui.component.UIComponent r1 = (com.tencent.mm.ui.component.UIComponent) r1
            boolean r1 = r1.onBackPressed()
            if (r1 == 0) goto Lf
            return
        L22:
            com.tencent.mm.plugin.finder.feed.ji r0 = r2.e7()
            boolean r0 = r0.R()
            if (r0 != 0) goto L46
            d05.z r0 = d05.z.f207384a
            d05.v r0 = r0.a(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.pg> r1 = com.tencent.mm.plugin.finder.viewmodel.component.pg.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.plugin.finder.viewmodel.component.pg r0 = (com.tencent.mm.plugin.finder.viewmodel.component.pg) r0
            r1 = 0
            boolean r0 = r0.C3(r1)
            if (r0 == 0) goto L47
        L46:
            r1 = 1
        L47:
            if (r1 != 0) goto L4c
            r2.finish()
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI.onBackPressed():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        k7();
    }

    @Override // com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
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
        View timelineView = ((FinderPagerView) findViewById(R.id.t99)).getTimelineView();
        kotlin.jvm.internal.o.e(timelineView, "null cannot be cast to non-null type android.view.ViewGroup");
        boolean z16 = true;
        layoutInflaterB.inflate(R.layout.aj9, (ViewGroup) timelineView, true);
        f7().f429268f.setPadding(0, com.tencent.mm.ui.nk.h(this), 0, 0);
        f7().f429264b.setOnClickListener(new nd(this));
        k7();
        f7().f429274l.setOnClickListener(new pd(this));
        CharSequence mMTitle = getMMTitle();
        if (mMTitle != null && mMTitle.length() != 0) {
            z16 = false;
        }
        if (z16) {
            c7().setVisibility(8);
        } else {
            c7().setVisibility(0);
            c7().setText(getMMTitle());
        }
        com.tencent.mm.ui.oj.f0(getWindow(), false);
        com.tencent.mm.ui.oj.e0(getWindow(), false);
        getWindow().getNavigationBarColor();
        setNavigationbarColor(getResources().getColor(R.color.f3));
        f7().f429268f.setVisibility(0);
        View viewFindViewById = findViewById(R.id.m6e);
        if (viewFindViewById != null) {
            viewFindViewById.setLayoutParams(new androidx.coordinatorlayout.widget.c(-1, -1));
            viewFindViewById.setBackgroundColor(getResources().getColor(R.color.rk));
        }
        h7();
        com.tencent.mm.plugin.finder.feed.ji jiVarE7 = e7();
        com.tencent.mm.plugin.finder.feed.mi miVarG7 = g7();
        BaseFinderFeedLoader baseFinderFeedLoaderD7 = d7();
        jiVarE7.n0(baseFinderFeedLoaderD7, miVarG7);
        if (this instanceof FinderTopicTimelineUI) {
            FrameLayout frameLayout = f7().f429265c;
            frameLayout.setVisibility(0);
            frameLayout.setOnClickListener(new sd(this));
            com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
            pgVar.f127399n = baseFinderFeedLoaderD7;
            pgVar.I3(getIntent().getExtras());
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e7().onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        e7().d0();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        e7().f0();
        k7();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        BaseFeedLoader.saveCache$default(d7(), getIntent(), d7().getInitPos(), null, 4, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(CharSequence charSequence) {
        super.setMMTitle(charSequence);
        CharSequence mMTitle = getMMTitle();
        if (mMTitle == null || mMTitle.length() == 0) {
            c7().setVisibility(8);
        } else {
            c7().setVisibility(0);
            c7().setText(getMMTitle());
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(int i16) {
        super.setMMTitle(i16);
        CharSequence mMTitle = getMMTitle();
        if (mMTitle == null || mMTitle.length() == 0) {
            c7().setVisibility(8);
        } else {
            c7().setVisibility(0);
            c7().setText(getMMTitle());
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(String str) {
        super.setMMTitle(str);
        CharSequence mMTitle = getMMTitle();
        if (mMTitle == null || mMTitle.length() == 0) {
            c7().setVisibility(8);
        } else {
            c7().setVisibility(0);
            c7().setText(getMMTitle());
        }
    }
}

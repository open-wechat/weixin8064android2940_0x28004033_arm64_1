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
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\b\b\u0002\u0010\u0006*\u00020\u00052\u00020\u0007B\u0007\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "M", "Lcom/tencent/mm/plugin/finder/feed/mi;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tencent/mm/plugin/finder/feed/ji;", "P", "Lcom/tencent/mm/plugin/finder/ui/MMFinderFeedDetailUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderLoaderFeedUI<M extends BaseFinderFeedLoader, V extends com.tencent.mm.plugin.finder.feed.mi, P extends com.tencent.mm.plugin.finder.feed.ji> extends MMFinderFeedDetailUI {

    /* renamed from: t */
    public static final /* synthetic */ int f103673t = 0;

    /* renamed from: q */
    public final oh5.g f103674q = oh5.h.a(new ae(this));

    /* renamed from: r */
    public final oh5.g f103675r = oh5.h.a(new yd(this));

    /* renamed from: s */
    public final oh5.g f103676s = oh5.h.a(new xd(this));

    public final TextView T6() {
        return (TextView) ((oh5.n) this.f103675r).getValue();
    }

    public abstract BaseFinderFeedLoader U6();

    public abstract com.tencent.mm.plugin.finder.feed.ji V6();

    public final y32.o W6() {
        return (y32.o) ((oh5.n) this.f103674q).getValue();
    }

    public abstract com.tencent.mm.plugin.finder.feed.mi X6();

    public abstract void Y6();

    public boolean Z6() {
        return this instanceof BizProfileTimelineUI;
    }

    public final void a7() {
        if ((com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A()) && com.tencent.mm.ui.oj.s0() && com.tencent.mm.ui.oj.N(getTaskId())) {
            W6().f429274l.setVisibility(0);
            W6().f429273k.setVisibility(0);
            W6().f429269g.setVisibility(4);
        } else {
            W6().f429274l.setVisibility(8);
            W6().f429273k.setVisibility(8);
            W6().f429269g.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSetB = ph5.p1.b(com.tencent.mm.plugin.finder.viewmodel.component.di.class, FinderBulletUIC.class, FinderSpeedControlUIC.class, qy.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, f73.n.class, dj2.h.class, com.tencent.mm.plugin.finder.viewmodel.component.f4.class, com.tencent.mm.plugin.finder.viewmodel.component.ni.class, com.tencent.mm.plugin.finder.viewmodel.component.y7.class, com.tencent.mm.plugin.finder.viewmodel.component.z7.class, mw.class, com.tencent.mm.plugin.finder.viewmodel.component.jf.class);
        if (Z6()) {
            hashSetB.add(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        }
        return hashSetB;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        FinderVideoLayout finderVideoLayout;
        super.onActivityResult(i16, i17, intent);
        if (-1 == i17 && i16 == 101) {
            RecyclerView recyclerView = X6().getRecyclerView();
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x003f  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            r2 = this;
            java.util.HashSet r0 = r2.getUiComponents()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()
            com.tencent.mm.ui.component.UIComponent r1 = (com.tencent.mm.ui.component.UIComponent) r1
            boolean r1 = r1.onBackPressed()
            if (r1 == 0) goto L8
            return
        L1b:
            com.tencent.mm.plugin.finder.feed.ji r0 = r2.V6()
            boolean r0 = r0.R()
            if (r0 != 0) goto L3f
            d05.z r0 = d05.z.f207384a
            d05.v r0 = r0.a(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.pg> r1 = com.tencent.mm.plugin.finder.viewmodel.component.pg.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.plugin.finder.viewmodel.component.pg r0 = (com.tencent.mm.plugin.finder.viewmodel.component.pg) r0
            r1 = 0
            boolean r0 = r0.C3(r1)
            if (r0 == 0) goto L40
        L3f:
            r1 = 1
        L40:
            if (r1 != 0) goto L45
            r2.finish()
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI.onBackPressed():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        a7();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!(this instanceof FinderHorizontalVideoHalfFeedUI)) {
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
            boolean z16 = true;
            layoutInflaterB.inflate(R.layout.aj9, (ViewGroup) bodyView, true);
            W6().f429268f.setPadding(0, com.tencent.mm.ui.nk.h(this), 0, 0);
            W6().f429264b.setOnClickListener(new ud(this));
            a7();
            W6().f429274l.setOnClickListener(new wd(this));
            CharSequence mMTitle = getMMTitle();
            if (mMTitle != null && mMTitle.length() != 0) {
                z16 = false;
            }
            if (z16) {
                T6().setVisibility(8);
            } else {
                T6().setVisibility(0);
                T6().setText(getMMTitle());
            }
            com.tencent.mm.ui.oj.f0(getWindow(), false);
            com.tencent.mm.ui.oj.e0(getWindow(), false);
            getWindow().getNavigationBarColor();
            setNavigationbarColor(getResources().getColor(R.color.f3));
            W6().f429268f.setVisibility(0);
            View viewFindViewById = findViewById(R.id.m6e);
            if (viewFindViewById != null) {
                viewFindViewById.setLayoutParams(new androidx.coordinatorlayout.widget.c(-1, -1));
                viewFindViewById.setBackgroundColor(getResources().getColor(R.color.rk));
            }
        }
        Y6();
        com.tencent.mm.plugin.finder.feed.ji jiVarV6 = V6();
        com.tencent.mm.plugin.finder.feed.mi miVarX6 = X6();
        BaseFinderFeedLoader baseFinderFeedLoaderU6 = U6();
        jiVarV6.n0(baseFinderFeedLoaderU6, miVarX6);
        if (Z6()) {
            FrameLayout frameLayout = W6().f429265c;
            frameLayout.setVisibility(0);
            frameLayout.setOnClickListener(new zd(this));
            com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
            pgVar.f127399n = baseFinderFeedLoaderU6;
            pgVar.I3(getIntent().getExtras());
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        V6().onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        V6().d0();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        V6().f0();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        BaseFeedLoader.saveCache$default(U6(), getIntent(), U6().getInitPos(), null, 4, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(CharSequence charSequence) {
        super.setMMTitle(charSequence);
        CharSequence mMTitle = getMMTitle();
        if (mMTitle == null || mMTitle.length() == 0) {
            T6().setVisibility(8);
        } else {
            T6().setVisibility(0);
            T6().setText(getMMTitle());
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(int i16) {
        super.setMMTitle(i16);
        CharSequence mMTitle = getMMTitle();
        if (mMTitle == null || mMTitle.length() == 0) {
            T6().setVisibility(8);
        } else {
            T6().setVisibility(0);
            T6().setText(getMMTitle());
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(String str) {
        super.setMMTitle(str);
        CharSequence mMTitle = getMMTitle();
        if (mMTitle == null || mMTitle.length() == 0) {
            T6().setVisibility(8);
        } else {
            T6().setVisibility(0);
            T6().setText(getMMTitle());
        }
    }
}

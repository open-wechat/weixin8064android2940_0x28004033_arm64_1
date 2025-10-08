package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.live.core.core.trtc.screencast.LiveScreenCastForegroundService;
import com.tencent.mm.plugin.finder.live.fragment.FinderLiveAnchorFragment;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorWithoutAffinityUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
@tw4.c9
@tw4.a(32)
@p55.d(0)
/* loaded from: classes3.dex */
public class FinderLiveAnchorWithoutAffinityUI extends MMLiveFinderUI {

    /* renamed from: s */
    public final String f103534s = "FinderLiveAnchorWithoutAffinityUI";

    /* renamed from: t */
    public FinderLiveAnchorFragment f103535t;

    public final void U6() {
        FinderLiveAnchorFragment finderLiveAnchorFragment = new FinderLiveAnchorFragment();
        this.f103535t = finderLiveAnchorFragment;
        finderLiveAnchorFragment.f105766n = false;
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        i2VarBeginTransaction.k(R.id.gd9, finderLiveAnchorFragment, null);
        i2VarBeginTransaction.f();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        FinderLiveAnchorFragment finderLiveAnchorFragment = this.f103535t;
        if (finderLiveAnchorFragment != null) {
            Iterator it = finderLiveAnchorFragment.f193368e.iterator();
            while (it.hasNext()) {
                ((UIComponent) it.next()).onBeforeFinish(getIntent());
            }
        }
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.e1);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.alq;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{com.tencent.mm.plugin.finder.live.viewmodel.w7.class, h12.b1.class, h12.s0.class, com.tencent.mm.plugin.finder.live.viewmodel.t5.class, com.tencent.mm.plugin.finder.live.viewmodel.h3.class, com.tencent.mm.plugin.finder.live.viewmodel.b6.class, ri2.f.class});
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String permission) {
        kotlin.jvm.internal.o.g(permission, "permission");
        if (kotlin.jvm.internal.o.b(permission, yt4.h0.CAMERA.f439632d)) {
            finish();
        } else {
            kotlin.jvm.internal.o.b(permission, yt4.h0.MICRO_PHONE.f439632d);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionGranted(String permission) {
        kotlin.jvm.internal.o.g(permission, "permission");
        if (kotlin.jvm.internal.o.b(permission, yt4.h0.CAMERA.f439632d)) {
            qb2.nc ncVar = qb2.nc.f334681a;
            ei0.v0 v0Var = qb2.nc.f334685c;
            th0.q qVar = v0Var instanceof th0.q ? (th0.q) v0Var : null;
            if (qVar != null) {
                qVar.Y0(null, qb2.nc.f334711w);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(permission, yt4.h0.MICRO_PHONE.f439632d)) {
            qb2.nc ncVar2 = qb2.nc.f334681a;
            ei0.v0 v0Var2 = qb2.nc.f334685c;
            th0.q qVar2 = v0Var2 instanceof th0.q ? (th0.q) v0Var2 : null;
            if (qVar2 != null) {
                qVar2.x0(true);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        getResources().getConfiguration().orientation = newConfig.orientation;
        String str = this.f103534s;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onConfigurationChanged", null);
        if (getIntent().getBooleanExtra("KEY_SUPPORT_RESET_FRAGMENT", false)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onConfigurationChanged resetFragment", null);
            getIntent().removeExtra("KEY_SUPPORT_RESET_FRAGMENT");
            getIntent().putExtra("KEY_PARAMS_RESET_LIVE", true);
            FinderLiveAnchorFragment finderLiveAnchorFragment = this.f103535t;
            if (finderLiveAnchorFragment != null) {
                androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
                i2VarBeginTransaction.j(finderLiveAnchorFragment);
                i2VarBeginTransaction.f();
            }
            U6();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            k0Var.checkFinishWhenDiffTask(this);
        }
        super.onCreate(bundle);
        getIntent().putExtra("KEY_PARAMS_RESET_LIVE", false);
        U6();
        String str = this.f103534s;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[onCreate]", null);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderLiveAnchorWithoutAffinityUI);
        aVar.sd(this, qq1.a.FinderLive);
        aVar.ae(this, 40, 25388);
        if (fi0.s.f229505b != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "#checkAndStartScreenCastGameService cast is running! ready to start service.", null);
            Intent intent = new Intent();
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, LiveScreenCastForegroundService.class);
            LiveScreenCastForegroundService.f64562g.a(intent, getClass(), 2);
            if (Build.VERSION.SDK_INT >= 26) {
                com.tencent.mm.sdk.platformtools.a3.f181960a.startForegroundService(intent);
            } else {
                com.tencent.mm.sdk.platformtools.a3.f181960a.startService(intent);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "#checkAndStartScreenCastGameService cast is not running. return", null);
        }
        xc2.e eVar = xc2.e.f422337a;
        xc2.e.b(eVar, "anchorlive.bottom.videosetting.makeup", false, false, 6, null);
        xc2.e.b(eVar, "startlive.bottom.videosetting.makeup", false, false, 6, null);
        xc2.e.b(eVar, "anchorlive.bottom.videosetting.beauty", false, false, 6, null);
        xc2.e.b(eVar, "startlive.bottom.videosetting.beauty", false, false, 6, null);
        xc2.e.b(eVar, "anchorlive.bottom.videosetting.filter", false, false, 6, null);
        xc2.e.b(eVar, "startlive.bottom.videosetting.filter", false, false, 6, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103534s, "[onDestroy]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103534s, "[onPause]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103534s, "[onResume]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103534s, "[onStart]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103534s, "[onStop]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
    }
}

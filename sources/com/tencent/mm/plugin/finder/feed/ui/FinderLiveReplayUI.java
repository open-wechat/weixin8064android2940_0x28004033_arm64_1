package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.replay.fragment.FinderLiveReplayFragment;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Set;
import kotlin.Metadata;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveReplayUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveReplayUI extends MMLiveFinderUI {

    /* renamed from: s */
    public int f103624s;

    /* renamed from: t */
    public FinderLiveReplayFragment f103625t;

    /* renamed from: u */
    public int f103626u = -1;

    public final void U6() {
        FinderLiveReplayFragment finderLiveReplayFragment = new FinderLiveReplayFragment();
        this.f103625t = finderLiveReplayFragment;
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        i2VarBeginTransaction.k(R.id.gd9, finderLiveReplayFragment, null);
        i2VarBeginTransaction.f();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void finish() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderLiveReplayUI.finish():void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ay8;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{wd2.t4.class, wd2.r4.class});
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public void initActivityCloseAnimation() {
        if (getIntent().getBooleanExtra("LAUNCH_WITH_ANIM", false)) {
            return;
        }
        super.initActivityCloseAnimation();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayUI", "[onConfigurationChanged] lastOrientation\uff1a" + this.f103626u + ",newConfig.orientation:" + newConfig.orientation, null);
        int i16 = this.f103626u;
        int i17 = newConfig.orientation;
        if (i16 != i17) {
            this.f103626u = i17;
            getIntent().putExtra("KEY_PARAMS_RESET_REPLAY", true);
            FinderLiveReplayFragment finderLiveReplayFragment = this.f103625t;
            if (finderLiveReplayFragment != null) {
                androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
                i2VarBeginTransaction.j(finderLiveReplayFragment);
                i2VarBeginTransaction.f();
            }
            U6();
        }
        com.tencent.mm.sdk.platformtools.k2.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Window window;
        View decorView;
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderLiveReplayUI)).sd(this, qq1.a.Finder);
        this.f103624s = getIntent().getIntExtra("KEY_PARAMS_SOURCE_TYPE", 0);
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("key_context_id");
        String stringExtra2 = getIntent().getStringExtra("key_click_tab_context_id");
        String stringExtra3 = getIntent().getStringExtra("key_click_sub_tab_context_id");
        String stringExtra4 = getIntent().getStringExtra("key_chnl_extra");
        if (!TextUtils.isEmpty(stringExtra)) {
            ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).f126832o = stringExtra;
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).f126836q = stringExtra2;
        }
        if (!TextUtils.isEmpty(stringExtra3)) {
            ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).f126838r = stringExtra3;
        }
        if (!TextUtils.isEmpty(stringExtra4)) {
            ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).D3(stringExtra4);
        }
        getIntent().putExtra("KEY_PARAMS_RESET_REPLAY", false);
        U6();
        if (!getIntent().getBooleanExtra("LAUNCH_WITH_ANIM", false) && (window = getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setBackgroundColor(-16777216);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayUI", "[onCreate]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        if (getIntent().getBooleanExtra("LAUNCH_WITH_ANIM", false)) {
            if (com.tencent.mm.ui.oj.C()) {
                setTheme(R.style.la);
            } else {
                setTheme(R.style.la);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayUI", "[onDestroy]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayUI", "[onPause]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayUI", "[onResume]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayUI", "[onStart]", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayUI", "[onStop]", null);
    }
}

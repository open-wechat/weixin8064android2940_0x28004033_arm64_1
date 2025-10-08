package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import com.tencent.mm.plugin.finder.viewmodel.component.yq;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderNewStyleTimelineUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderNewStyleTimelineUI extends MMFinderUI {

    /* renamed from: q */
    public final String f103690q = "FinderNewStyleTimelineUI";

    /* renamed from: r */
    public final oh5.g f103691r = oh5.h.a(new Cif(this));

    /* renamed from: s */
    public FinderLikeDrawer f103692s;

    /* renamed from: t */
    public boolean f103693t;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 162;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 6;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        return false;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{yq.class, mr2.n.class, com.tencent.mm.plugin.finder.viewmodel.component.di.class, com.tencent.mm.plugin.finder.viewmodel.component.y7.class, com.tencent.mm.plugin.finder.viewmodel.component.z7.class, com.tencent.mm.plugin.finder.viewmodel.component.ni.class, FinderBulletUIC.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.t8.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.z4.class)), FinderSpeedControlUIC.class, qy.class, com.tencent.mm.plugin.finder.viewmodel.component.pg.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.e6.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.i6.class)), xo2.f.class});
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f103690q, "onBackPressed!", null);
        FinderLikeDrawer finderLikeDrawer = this.f103692s;
        if (finderLikeDrawer != null) {
            if (finderLikeDrawer == null) {
                kotlin.jvm.internal.o.o("friendLikeDrawer");
                throw null;
            }
            if (finderLikeDrawer.q()) {
                FinderLikeDrawer finderLikeDrawer2 = this.f103692s;
                if (finderLikeDrawer2 != null) {
                    finderLikeDrawer2.u();
                    return;
                } else {
                    kotlin.jvm.internal.o.o("friendLikeDrawer");
                    throw null;
                }
            }
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mController.H0(getResources().getColor(R.color.f3));
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        oh5.g gVar = this.f103691r;
        ((y32.o) ((oh5.n) gVar).getValue()).f429268f.setVisibility(0);
        ((y32.o) ((oh5.n) gVar).getValue()).f429268f.setBackground(null);
        ((y32.o) ((oh5.n) gVar).getValue()).f429264b.setOnClickListener(new jf(this));
        mr2.n nVar = (mr2.n) d05.z.f207384a.a(this).a(mr2.n.class);
        nVar.getClass();
        we2.q qVar = nVar.f306338f;
        if (qVar != null) {
            qVar.f391401g = "PlayerDetail";
        }
        this.f103692s = FinderLikeDrawer.D.a(this, getWindow(), 1, false);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderNewStyleTimelineUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.ae(this, x61.r0.CTRL_INDEX, 24184);
        if (getIntent().getBooleanExtra("key_from_topstory", false)) {
            StringBuilder sb6 = new StringBuilder("setCgiPolicyFinder for topstory, contextId:");
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            sb6.append(fx1.b.c());
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("FinderNewStyleTimelineUI", sb6.toString(), null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(this, 12, 1, true);
            SystemClock.elapsedRealtime();
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new kf(this));
        this.f103693t = getIntent().getBooleanExtra("key_autoFloatBallWhenBack", false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        int i17 = getContext().getResources().getConfiguration().orientation;
        if (i16 == 4 && i17 != 2) {
            a20 a20Var = a20.f118939a;
            int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.P5).getValue()).p()).intValue();
            boolean z16 = iIntValue == 1 || iIntValue == 2;
            d05.z zVar = d05.z.f207384a;
            boolean z17 = ((com.tencent.mm.plugin.finder.viewmodel.component.pg) zVar.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class)).f127395g;
            com.tencent.mm.plugin.finder.feed.dj djVar = ((yq) zVar.a(this).a(yq.class)).f128412e;
            if (djVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            boolean z18 = djVar.f100716i;
            com.tencent.mm.sdk.platformtools.m2.j(this.f103690q, "checkAutoFloatBall,enableAutoFloatBall=" + z16 + ",requestAutoFloatBall=" + this.f103693t + ",hasTriggerAdd=" + z17 + ", isWaitingAutoContinuePlay:" + z18 + '!', null);
            if (z16 && this.f103693t && !z17 && !z18) {
                com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) zVar.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
                pgVar.f127395g = true;
                com.tencent.mm.plugin.finder.viewmodel.component.pg.B3(pgVar, false, false, false, ((dz0.w6) bv4.n0.c(dz0.w6.class)).U, iIntValue == 2, false, 38, null);
            }
        }
        return super.onKeyDown(i16, event);
    }
}

package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.MMActivity;
import wq4.az3;
import wq4.v61;
import wq4.w61;

/* loaded from: classes3.dex */
public final class o3 extends d72.b {

    /* renamed from: m */
    public int f431386m;

    /* renamed from: n */
    public int f431387n;

    /* renamed from: o */
    public int f431388o;

    /* renamed from: p */
    public com.tencent.mm.sdk.platformtools.e4 f431389p;

    /* renamed from: q */
    public com.tencent.mm.sdk.platformtools.e4 f431390q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431386m = -1;
        this.f431387n = -1;
        this.f431388o = -1;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "onCleared", null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "onLiveDeactivate!", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLivePause() {
        super.onLivePause();
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f431389p;
        if (e4Var != null) {
            e4Var.d();
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = this.f431390q;
        if (e4Var2 != null) {
            e4Var2.d();
        }
        ah0.v.V(new i3(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        String str;
        w61 w61Var;
        super.onLiveStart(v61Var);
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f431389p;
        if (e4Var != null) {
            e4Var.d();
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = this.f431390q;
        if (e4Var2 != null) {
            e4Var2.d();
        }
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveSlideToCloseGuideController", "hostActivity is null", null);
            return;
        }
        boolean z16 = true;
        boolean booleanExtra = mMActivityA3.getIntent().getBooleanExtra("KEY_ENTER_LIVE_BACK_NEED_MINI_WINDOW", true);
        com.tencent.mm.sdk.platformtools.m2.j("SlideToCloseLiveHelper", "curLiveRoomSwipeToClosed backNeedMiniWindow=" + booleanExtra, null);
        boolean z17 = booleanExtra ^ true;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "onLiveStart swipeToClosed=" + z17, null);
        if (z17) {
            az3 az3Var = (v61Var == null || (w61Var = (w61) v61Var.getCustom(85)) == null) ? null : (az3) w61Var.getCustom(16);
            boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_FUN_USED_BOOLEAN_SYNC, false);
            x52.nl nlVar = x52.nl.f420402a;
            boolean z18 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420561t6).getValue()).p()).intValue() == 1;
            boolean zE5 = ((zd2.v0) business(zd2.v0.class)).e5();
            boolean zB3 = ((zd2.x6) business(zd2.x6.class)).B3();
            StringBuilder sb6 = new StringBuilder("onLiveStart usedSwipeFun=");
            sb6.append(zO);
            sb6.append(" slideToCloseFunEnable=");
            sb6.append(z18);
            sb6.append(" isMultiStream=");
            sb6.append(zB3);
            sb6.append(" isVrLive=");
            sb6.append(zE5);
            sb6.append(' ');
            if (az3Var != null) {
                str = "tipTimes=" + az3Var.getInteger(1) + " enterLiveTimeSecond=" + az3Var.getInteger(0) + " days_between_tip=" + az3Var.getInteger(2);
            } else {
                str = null;
            }
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", sb6.toString(), null);
            if (!z18 || zO || zE5 || zB3) {
                return;
            }
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_TIP_LIMIT_TIMES_INT_SYNC;
            this.f431386m = r2VarD.r(y2Var, -1);
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_TIP_ENTER_LIVE_SECOND_INT_SYNC;
            this.f431387n = r2VarD2.r(y2Var2, -1);
            com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_TIP_INTERVAL_DAYS_BETWEEN_TIP_INT_SYNC;
            this.f431388o = r2VarD3.r(y2Var3, -1);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "tryToUpdateConfig old maxLimitTimes=" + this.f431386m + " enterLiveSecondCanTip=" + this.f431387n + " tipIntervalDays=" + this.f431388o, null);
            if (!(az3Var != null && az3Var.getInteger(1) == this.f431386m)) {
                this.f431386m = az3Var != null ? az3Var.getInteger(1) : -1;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "Update maxLimitTimes=" + this.f431386m, null);
                rg0.j1.u().d().x(y2Var, Integer.valueOf(this.f431386m));
            }
            if (!(az3Var != null && az3Var.getInteger(0) == this.f431387n)) {
                this.f431387n = az3Var != null ? az3Var.getInteger(0) : -1;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "Update enterLiveSecondCanTip=" + this.f431387n, null);
                rg0.j1.u().d().x(y2Var2, Integer.valueOf(this.f431387n));
            }
            if (!(az3Var != null && az3Var.getInteger(2) == this.f431388o)) {
                this.f431388o = az3Var != null ? az3Var.getInteger(2) : -1;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "Update tipIntervalDays=" + this.f431388o, null);
                rg0.j1.u().d().x(y2Var3, Integer.valueOf(this.f431388o));
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "tryToUpdateConfig new maxLimitTimes=" + this.f431386m + " enterLiveSecondCanTip=" + this.f431387n + " tipIntervalDays=" + this.f431388o, null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "tryToStartGuideTimer", null);
            if (this.f431386m <= 0 || this.f431387n <= 0 || this.f431388o <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveSlideToCloseGuideController", "tryToStartGuideTimer configParamsInvalid", null);
                return;
            }
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_TIP_SHOWN_TIMES_INT_SYNC, 0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "limitOfTimes shownTimes=" + iR + " maxLimitTimes=" + this.f431386m, null);
            if (iR >= this.f431386m) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveSlideToCloseGuideController", "tryToStartGuideTimer limitOfTimes", null);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_TIP_LAST_SHOWN_MS_LONG_SYNC, 0L);
            if (jCurrentTimeMillis > this.f431388o * 86400000 && jCurrentTimeMillis >= 1800000) {
                z16 = false;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveSlideToCloseGuideController", "tryToStartGuideTimer tipIntervalNotMet", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.e4 e4Var3 = this.f431389p;
            if (e4Var3 != null) {
                e4Var3.d();
            }
            int i16 = this.f431387n;
            n3 n3Var = new n3(this);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "startShowGuideTimer delaySecond=" + i16, null);
            com.tencent.mm.sdk.platformtools.e4 e4Var4 = new com.tencent.mm.sdk.platformtools.e4("ShownSlideToClose::Timer", (com.tencent.mm.sdk.platformtools.d4) new m3(n3Var), false);
            long j16 = ((long) i16) * 1000;
            e4Var4.c(j16, j16);
            this.f431389p = e4Var4;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "onViewMount", null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f431389p;
        if (e4Var != null) {
            e4Var.d();
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = this.f431390q;
        if (e4Var2 != null) {
            e4Var2.d();
        }
        ah0.v.V(new i3(this));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "onViewUnmount", null);
    }
}

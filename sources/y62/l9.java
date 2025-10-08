package y62;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveAnchorDataPanelView;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveInfiniteLoopView;
import wq4.g21;
import wq4.v61;
import wq4.x32;
import wq4.y32;
import wq4.yw3;

/* loaded from: classes3.dex */
public final class l9 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public boolean f431172m;

    /* renamed from: n, reason: collision with root package name */
    public yw3 f431173n;

    /* renamed from: o, reason: collision with root package name */
    public FinderLiveAnchorDataPanelView f431174o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static final void N3(l9 l9Var, String str) {
        l9Var.getClass();
        if (!md2.k4.f304092a.I1(l9Var.getStore().getLiveRoomData())) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", "checkPollingBannerData: switch is off, source=" + str, null);
            l9Var.T3();
            return;
        }
        if (!((zd2.v0) l9Var.business(zd2.v0.class)).W4()) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", "checkPollingBannerData: live is not started, source=" + str, null);
            l9Var.T3();
            return;
        }
        if (l9Var.f431172m) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", "checkPollingBannerData: has started, source=" + str, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", "checkPollingBannerData: start, source=" + str, null);
            l9Var.f431172m = true;
            qb2.nc.f334695h.e(35, new y32(), new e9(l9Var, str, x32.class), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(y62.l9 r23, kotlin.coroutines.Continuation r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.l9.O3(y62.l9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void P3() {
        if (md2.k4.f304092a.C1(getStore().getLiveRoomData())) {
            ld2.u.p(this, null, null, new c9(this, null), 3, null);
        }
    }

    public final FinderLiveAnchorDataPanelView Q3() {
        if (this.f431174o == null) {
            View viewInflate = com.tencent.mm.ui.ad.b(B3()).inflate(R.layout.dqq, (ViewGroup) null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderLiveAnchorDataPanelView");
            FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView = (FinderLiveAnchorDataPanelView) viewInflate;
            this.f431174o = finderLiveAnchorDataPanelView;
            finderLiveAnchorDataPanelView.setOnExpandListener(new h9(this));
        }
        return this.f431174o;
    }

    public final void R3(String str) {
        S3(false);
        if (md2.k4.f304092a.C1(getStore().getLiveRoomData())) {
            FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelViewQ3 = Q3();
            if (finderLiveAnchorDataPanelViewQ3 != null) {
                finderLiveAnchorDataPanelViewQ3.f(str);
            }
            T3();
        }
    }

    public final void S3(boolean z16) throws Resources.NotFoundException {
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = (FinderLiveInfiniteLoopView) F3(R.id.teh);
        if (finderLiveInfiniteLoopView != null) {
            if (z16) {
                FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelViewQ3 = Q3();
                if (finderLiveAnchorDataPanelViewQ3 != null) {
                    finderLiveInfiniteLoopView.c(finderLiveAnchorDataPanelViewQ3);
                }
            } else {
                FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelViewQ32 = Q3();
                if (finderLiveAnchorDataPanelViewQ32 != null) {
                    finderLiveInfiniteLoopView.f(finderLiveAnchorDataPanelViewQ32);
                }
            }
        }
        boolean zIsShown = finderLiveInfiniteLoopView != null ? finderLiveInfiniteLoopView.isShown() : false;
        View viewF3 = F3(R.id.egj);
        if (viewF3 != null) {
            ViewGroup.LayoutParams layoutParams = viewF3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = zIsShown ? B3().getResources().getDimensionPixelOffset(R.dimen.f36518cz) : -2;
            }
            viewF3.requestLayout();
        }
        View viewF32 = F3(R.id.fj9);
        if (viewF32 != null) {
            ViewGroup.LayoutParams layoutParams2 = viewF32.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = zIsShown ? B3().getResources().getDimensionPixelOffset(R.dimen.f36550dv) : 0;
            }
            viewF32.requestLayout();
        }
    }

    public final void T3() {
        com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", "stopPollingBannerData: startPolling=" + this.f431172m + ", isPanelEnable=" + md2.k4.f304092a.I1(getStore().getLiveRoomData()), null);
        this.f431172m = false;
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.f(35);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", "onLiveActivate:", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        R3("onLiveEnd");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        super.onLiveMsg(g21Var);
        if (md2.k4.f304092a.C1(getStore().getLiveRoomData())) {
            ld2.u.p(this, null, null, new i9(this, null), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        StringBuilder sb6 = new StringBuilder("onLiveStart: isAnchorOrAssistant=");
        md2.k4 k4Var = md2.k4.f304092a;
        sb6.append(k4Var.C1(getStore().getLiveRoomData()));
        com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", sb6.toString(), null);
        if (k4Var.C1(getStore().getLiveRoomData())) {
            ld2.u.p(this, null, null, new j9(this, null), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        StringBuilder sb6 = new StringBuilder("onViewMount: isAnchorOrAssistant=");
        md2.k4 k4Var = md2.k4.f304092a;
        sb6.append(k4Var.C1(getStore().getLiveRoomData()));
        com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", sb6.toString(), null);
        if (k4Var.C1(getStore().getLiveRoomData()) && ((zd2.v0) business(zd2.v0.class)).W4()) {
            ld2.u.p(this, null, null, new k9(this, null), 3, null);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        R3("onViewUnmount");
        this.f431174o = null;
    }
}

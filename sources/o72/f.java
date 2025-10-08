package o72;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class f extends d72.b implements d72.e, h72.c {

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f317073m;

    /* renamed from: n, reason: collision with root package name */
    public ShellView f317074n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f317075o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f317076p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(boolean z16) {
        kc kcVar;
        O3();
        RelativeLayout relativeLayout = this.f317073m;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (z16 && this.f317076p && (kcVar = this.f208501e) != null) {
            kcVar.onScreenClear(false);
        }
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        int size = micInfoData.f296809b.size();
        m2.j("FinderLiveScreenShotShareCardController", "#onMicInfoChanged size=" + size, null);
        this.f317075o = size > 1;
    }

    public final void O3() {
        ShellView shellView = this.f317074n;
        if (shellView != null) {
            ScreenShotView screenShotView = shellView.f105747d;
            if (screenShotView == null) {
                kotlin.jvm.internal.o.o("screenShotView");
                throw null;
            }
            screenShotView.f105732g.setImageBitmap(null);
            screenShotView.f105735m.setImageBitmap(null);
            screenShotView.f105736n.setImageBitmap(null);
            screenShotView.f105737o.setImageBitmap(null);
            screenShotView.f105738p.setImageBitmap(null);
            screenShotView.f105739q.setText("");
            screenShotView.f105740r.setText("");
            screenShotView.f105741s.setImageBitmap(null);
            ViewParent parent = shellView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(shellView);
            }
            this.f317074n = null;
        }
    }

    @Override // d72.e
    public boolean onBackPress() {
        RelativeLayout relativeLayout = this.f317073m;
        if (!(relativeLayout != null && relativeLayout.getVisibility() == 0)) {
            return false;
        }
        N3(true);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        RelativeLayout relativeLayout = (RelativeLayout) G3(R.id.fkq, R.id.fkp);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
            relativeLayout.setOnClickListener(new d(this));
        } else {
            relativeLayout = null;
        }
        this.f317073m = relativeLayout;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        N3(false);
        this.f317073m = null;
    }
}

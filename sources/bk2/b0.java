package bk2;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;

/* loaded from: classes3.dex */
public final class b0 extends com.tencent.mm.plugin.finder.live.plugin.i {

    /* renamed from: p */
    public final String f16669p;

    /* renamed from: q */
    public final oh5.g f16670q;

    /* renamed from: r */
    public final oh5.g f16671r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ViewGroup root, aj0.c statusMonitor) throws Resources.NotFoundException {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f16669p = "ReplayMiniViewPlugin";
        root.setOnClickListener(new w(this));
        k4.f304092a.e(this);
        this.f16670q = oh5.h.a(new z(this));
        this.f16671r = oh5.h.a(new a0(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // aj0.a
    public void L0() {
        m2.j(this.f16669p, "start", null);
        R0().removeCallbacks((x) ((oh5.n) this.f16671r).getValue());
    }

    @Override // aj0.a
    public void N0() {
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a);
        m2.j(this.f16669p, "stop, permission:" + zYa + ", manualMinimum:" + ((dk2.j) S0().a(dk2.j.class)).f212134w, null);
        if (zYa || !((dk2.j) S0().a(dk2.j.class)).f212134w) {
            return;
        }
        R0().postDelayed((x) ((oh5.n) this.f16671r).getValue(), 20000L);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        ek2.d0 uiClickListener;
        ((dk2.j) S0().a(dk2.j.class)).M3(true);
        com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = R0();
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = k0VarR0 instanceof FinderLiveReplayPluginLayout ? (FinderLiveReplayPluginLayout) k0VarR0 : null;
        if (finderLiveReplayPluginLayout == null || (uiClickListener = finderLiveReplayPluginLayout.getUiClickListener()) == null) {
            return;
        }
        uiClickListener.b();
    }
}

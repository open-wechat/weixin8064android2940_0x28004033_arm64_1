package s72;

import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import qb2.nc;

/* loaded from: classes3.dex */
public final class h1 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f352987d;

    public h1(j1 j1Var) {
        this.f352987d = j1Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f352987d.f353030e, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0Var2 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0Var2 : null;
        if (!(finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getIsPresentedInTimeLineUI() : false) || (k0Var = nc.f334687d) == null) {
            return;
        }
        k0Var.keyboardChange(i16 > 0, i16);
    }
}

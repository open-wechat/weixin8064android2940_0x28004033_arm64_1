package p62;

import com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC;

/* loaded from: classes3.dex */
public final class x1 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAnchorUIC f325213d;

    public x1(FinderLiveAnchorUIC finderLiveAnchorUIC) {
        this.f325213d = finderLiveAnchorUIC;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        FinderLiveAnchorUIC finderLiveAnchorUIC = this.f325213d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveAnchorUIC.f105688d, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        boolean z17 = i16 > 0;
        if (finderLiveAnchorUIC.f105689e == z17) {
            return;
        }
        finderLiveAnchorUIC.f105689e = z17;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = finderLiveAnchorUIC.f105690f;
        if (k0Var != null) {
            k0Var.keyboardChange(z17, i16);
        }
    }
}

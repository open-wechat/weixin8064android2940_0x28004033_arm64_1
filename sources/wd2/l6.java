package wd2;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;

/* loaded from: classes3.dex */
public final class l6 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f390957d;

    public l6(o6 o6Var) {
        this.f390957d = o6Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        boolean z17 = i16 > 0;
        o6 o6Var = this.f390957d;
        o6Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[keyboardChange], show:" + z17 + ", height:" + i16 + ", lastKeyBoardHeight:" + o6Var.f390998e, null);
        if (o6Var.f390997d == z17 && o6Var.f390998e == i16) {
            return;
        }
        o6Var.f390998e = i16;
        o6Var.f390997d = z17;
        FinderLiveViewCallback finderLiveViewCallback = o6Var.f391005o;
        if (finderLiveViewCallback == null || (finderLiveVisitorPluginLayout = finderLiveViewCallback.f105655t.f378679e) == null) {
            return;
        }
        finderLiveVisitorPluginLayout.keyboardChange(z17, i16);
    }
}

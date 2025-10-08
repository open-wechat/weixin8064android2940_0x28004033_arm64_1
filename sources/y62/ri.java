package y62;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class ri implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti f431632d;

    public ri(ti tiVar) {
        this.f431632d = tiVar;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        ti tiVar = this.f431632d;
        com.tencent.mm.sdk.platformtools.m2.j(tiVar.f431805m, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        LiveBottomSheetPanel liveBottomSheetPanel = tiVar.f431808p;
        if (liveBottomSheetPanel != null) {
            liveBottomSheetPanel.setPadding(0, 0, 0, (i16 < 0 ? 0 : i16) + tiVar.B3().getResources().getDimensionPixelOffset(R.dimen.f36506cn));
        }
        tiVar.G = i16 > 0;
    }
}

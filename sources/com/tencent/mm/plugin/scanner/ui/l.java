package com.tencent.mm.plugin.scanner.ui;

/* loaded from: classes3.dex */
public class l implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ HighlightRectSideView f150241d;

    public l(HighlightRectSideView highlightRectSideView) {
        this.f150241d = highlightRectSideView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        HighlightRectSideView highlightRectSideView = this.f150241d;
        highlightRectSideView.f149951m++;
        highlightRectSideView.invalidate();
        return true;
    }
}

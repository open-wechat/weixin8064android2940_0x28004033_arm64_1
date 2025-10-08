package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n7 implements com.tencent.mm.ui.ti {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedUI f121849a;

    public n7(FinderLikedFeedUI finderLikedFeedUI) {
        this.f121849a = finderLikedFeedUI;
    }

    @Override // com.tencent.mm.ui.ti
    public void a() {
        int i16 = FinderLikedFeedUI.B;
        this.f121849a.T6().f429275m.setImageResource(R.raw.icons_outlined_merge);
    }

    @Override // com.tencent.mm.ui.ti
    public void b() {
        int i16 = FinderLikedFeedUI.B;
        this.f121849a.T6().f429275m.setImageResource(R.raw.icons_outlined_sperated);
    }
}

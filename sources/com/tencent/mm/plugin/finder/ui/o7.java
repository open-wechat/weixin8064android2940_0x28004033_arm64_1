package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class o7 implements com.tencent.mm.ui.ud {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedUI f121879a;

    public o7(FinderLikedFeedUI finderLikedFeedUI) {
        this.f121879a = finderLikedFeedUI;
    }

    @Override // com.tencent.mm.ui.ud
    public void a() {
        int i16 = FinderLikedFeedUI.B;
        this.f121879a.T6().f429275m.setImageResource(R.raw.icons_outlined_merge);
    }

    @Override // com.tencent.mm.ui.ud
    public void b() {
        int i16 = FinderLikedFeedUI.B;
        this.f121879a.T6().f429275m.setImageResource(R.raw.icons_outlined_sperated);
    }
}

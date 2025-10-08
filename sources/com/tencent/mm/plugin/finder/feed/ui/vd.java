package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class vd implements com.tencent.mm.ui.ud {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLoaderFeedUI f104820a;

    public vd(FinderLoaderFeedUI finderLoaderFeedUI) {
        this.f104820a = finderLoaderFeedUI;
    }

    @Override // com.tencent.mm.ui.ud
    public void a() {
        int i16 = FinderLoaderFeedUI.f103673t;
        this.f104820a.W6().f429275m.setImageResource(R.raw.icons_outlined_merge);
    }

    @Override // com.tencent.mm.ui.ud
    public void b() {
        int i16 = FinderLoaderFeedUI.f103673t;
        this.f104820a.W6().f429275m.setImageResource(R.raw.icons_outlined_sperated);
    }
}

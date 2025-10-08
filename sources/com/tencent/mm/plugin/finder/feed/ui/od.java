package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class od implements com.tencent.mm.ui.ud {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLoaderFeedSupportSlideUI f104591a;

    public od(FinderLoaderFeedSupportSlideUI finderLoaderFeedSupportSlideUI) {
        this.f104591a = finderLoaderFeedSupportSlideUI;
    }

    @Override // com.tencent.mm.ui.ud
    public void a() {
        int i16 = FinderLoaderFeedSupportSlideUI.f103669y;
        this.f104591a.f7().f429275m.setImageResource(R.raw.icons_outlined_merge);
    }

    @Override // com.tencent.mm.ui.ud
    public void b() {
        int i16 = FinderLoaderFeedSupportSlideUI.f103669y;
        this.f104591a.f7().f429275m.setImageResource(R.raw.icons_outlined_sperated);
    }
}

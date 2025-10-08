package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class k implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104464d;

    public k(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        this.f104464d = finderAlbumTimelineUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            FinderAlbumTimelineUI finderAlbumTimelineUI = this.f104464d;
            g4Var.j(finderAlbumTimelineUI.G, finderAlbumTimelineUI.getContext().getString(R.string.f46531yh), R.raw.finder_icons_filled_share, finderAlbumTimelineUI.getContext().getResources().getColor(R.color.f35342m), false);
            g4Var.j(finderAlbumTimelineUI.H, finderAlbumTimelineUI.getContext().getString(R.string.f47933f54), R.raw.bottomsheet_icon_moment, 0, false);
        }
    }
}

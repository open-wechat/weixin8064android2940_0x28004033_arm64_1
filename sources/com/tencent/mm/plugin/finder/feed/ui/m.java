package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class m implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104521d;

    public m(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        this.f104521d = finderAlbumTimelineUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        int i16 = FinderAlbumTimelineUI.I;
        FinderAlbumTimelineUI finderAlbumTimelineUI = this.f104521d;
        f3Var.Vc(finderAlbumTimelineUI.c7(), 0, 3L, "", 0L, FinderAlbumTimelineUI.b7(finderAlbumTimelineUI));
    }
}

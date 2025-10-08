package com.tencent.mm.plugin.gallery.model;

import ft2.e2;
import ft2.f2;

/* loaded from: classes10.dex */
public class PrivateAlbumItem extends GalleryItem$AlbumItem {

    /* renamed from: p */
    public final e2 f130063p;

    public PrivateAlbumItem(e2 e2Var) {
        super(e2Var.f233392d, e2Var.f233393e);
        this.f130063p = e2Var;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem
    public String h() {
        return this.f130063p.f233395g;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem
    public long i() {
        return this.f130063p.f233394f;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem
    public String m() {
        return this.f130063p.f233395g;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem
    public int n() {
        f2 f2Var = this.f130063p.f233396h;
        return (f2Var == null || !f2Var.f233404c) ? 1 : 2;
    }
}

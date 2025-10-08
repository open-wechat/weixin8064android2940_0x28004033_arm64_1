package com.tencent.mm.plugin.finder.view;

/* loaded from: classes10.dex */
public final class v9 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ FinderGridGalleryView f125168a;

    public v9(FinderGridGalleryView finderGridGalleryView) {
        this.f125168a = finderGridGalleryView;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        FinderGridGalleryView finderGridGalleryView = this.f125168a;
        finderGridGalleryView.f123338q = z16 ? finderGridGalleryView.f123340s : 1;
        qt2.g2 g2Var = finderGridGalleryView.f123334m;
        if (g2Var == null) {
            kotlin.jvm.internal.o.o("albumAdapter");
            throw null;
        }
        if (((qt2.a) g2Var).F() > finderGridGalleryView.f123338q) {
            qt2.g2 g2Var2 = finderGridGalleryView.f123334m;
            if (g2Var2 == null) {
                kotlin.jvm.internal.o.o("albumAdapter");
                throw null;
            }
            ((qt2.a) g2Var2).f339701g.clear();
            qt2.g2 g2Var3 = finderGridGalleryView.f123334m;
            if (g2Var3 == null) {
                kotlin.jvm.internal.o.o("albumAdapter");
                throw null;
            }
            g2Var3.notifyDataSetChanged();
        }
        qt2.g2 g2Var4 = finderGridGalleryView.f123334m;
        if (g2Var4 != null) {
            ((qt2.a) g2Var4).f339698d = finderGridGalleryView.f123338q;
        } else {
            kotlin.jvm.internal.o.o("albumAdapter");
            throw null;
        }
    }
}

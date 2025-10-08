package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumUI f122096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f122097e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$VideoMediaItem f122098f;

    public t0(FinderAlbumUI finderAlbumUI, com.tencent.mm.ui.widget.dialog.v1 v1Var, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem) {
        this.f122096d = finderAlbumUI;
        this.f122097e = v1Var;
        this.f122098f = galleryItem$VideoMediaItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderAlbumUI$showLongVideoPostDialog$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderAlbumUI.f120802m2;
        FinderAlbumUI finderAlbumUI = this.f122096d;
        finderAlbumUI.getClass();
        boolean z16 = System.currentTimeMillis() - finderAlbumUI.f120805e2 < 1000;
        finderAlbumUI.f120805e2 = System.currentTimeMillis();
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "onSendItemClick: long video btn hit double click check", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderAlbumUI$showLongVideoPostDialog$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        finderAlbumUI.f120806f2 = true;
        this.f122097e.o();
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        Intent intent = finderAlbumUI.getIntent();
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = this.f122098f;
        FinderPostRouterUI.M.a(finderAlbumUI, intent, galleryItem$VideoMediaItem.f130043d, galleryItem$VideoMediaItem.f130061y, galleryItem$VideoMediaItem.f130060x, finderAlbumUI.f120803c2, true, 5);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderAlbumUI$showLongVideoPostDialog$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

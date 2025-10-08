package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f142381d;

    /* renamed from: e */
    public final /* synthetic */ q f142382e;

    public i(b bVar, q qVar) {
        this.f142381d = bVar;
        this.f142382e = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewRecyclerUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f142381d;
        ab3.j jVar = ((hb3.a) bVar.B3().f233591g).f260459f;
        if (jVar != null) {
            GalleryItem$MediaItem galleryItem$MediaItem = jVar.f2167m;
            if (galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem) {
                kotlin.jvm.internal.o.e(galleryItem$MediaItem, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.model.GalleryItem.VideoMediaItem");
                Integer numValueOf = Integer.valueOf(((GalleryItem$VideoMediaItem) galleryItem$MediaItem).f130059w);
                if (numValueOf != null && numValueOf.intValue() <= 2000) {
                    q qVar = this.f142382e;
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(qVar.getActivity());
                    r1Var.g(qVar.getResources().getString(R.string.h43));
                    r1Var.n(qVar.getResources().getString(R.string.vi));
                    r1Var.o();
                    ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewRecyclerUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
            }
            jVar.f2165h = !jVar.f2165h;
            bVar.B3().v(new hb3.d(hb3.c.f260463f, jVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewRecyclerUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

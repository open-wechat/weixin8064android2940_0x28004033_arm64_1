package iq4;

import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;

/* loaded from: classes10.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f272033d;

    public h(i iVar) {
        this.f272033d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f272033d;
        g gVar = iVar.f272038f;
        if (gVar != null) {
            GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = iVar.f272037e;
            kotlin.jvm.internal.o.d(galleryItem$VideoMediaItem);
            ((e) gVar).a(iVar, galleryItem$VideoMediaItem.f130059w);
        }
    }
}

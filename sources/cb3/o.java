package cb3;

import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;

/* loaded from: classes10.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f21773d;

    public o(p pVar) {
        this.f21773d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f21773d;
        n nVar = pVar.f21779g;
        if (nVar != null) {
            GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = pVar.f21778f;
            kotlin.jvm.internal.o.d(galleryItem$VideoMediaItem);
            int i16 = galleryItem$VideoMediaItem.f130059w;
            GalleryItem$VideoMediaItem galleryItem$VideoMediaItem2 = pVar.f21778f;
            kotlin.jvm.internal.o.d(galleryItem$VideoMediaItem2);
            ((l) nVar).a(pVar, i16, galleryItem$VideoMediaItem2.f130055s);
        }
    }
}

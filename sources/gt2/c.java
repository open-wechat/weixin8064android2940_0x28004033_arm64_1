package gt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.Comparator;

/* loaded from: classes10.dex */
public final class c implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final c f255747d = new c();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) obj;
        GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) obj2;
        long j16 = galleryItem$MediaItem.f130048i;
        long j17 = galleryItem$MediaItem2.f130048i;
        return j16 == j17 ? kotlin.jvm.internal.o.j(galleryItem$MediaItem2.f130047h, galleryItem$MediaItem.f130047h) : j17 < j16 ? -1 : 1;
    }
}

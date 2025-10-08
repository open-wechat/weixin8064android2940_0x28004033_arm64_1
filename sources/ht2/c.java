package ht2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c extends b {

    /* renamed from: g, reason: collision with root package name */
    public final GalleryItem$AlbumItem f264809g;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(GalleryItem$AlbumItem privateAlbumItem) {
        o.g(privateAlbumItem, "privateAlbumItem");
        String str = privateAlbumItem.f130028d;
        String str2 = str == null ? "" : str;
        String str3 = privateAlbumItem.f130031g;
        super(str2, null, str3 == null ? "" : str3, false, 0, 26, null);
        this.f264809g = privateAlbumItem;
    }
}

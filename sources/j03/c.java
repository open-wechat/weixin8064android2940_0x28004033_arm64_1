package j03;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f275297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f275298b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f275299c;

    public c(n nVar, GalleryItem$MediaItem galleryItem$MediaItem, int i16) {
        this.f275299c = nVar;
        this.f275297a = galleryItem$MediaItem;
        this.f275298b = i16;
    }

    public void a(boolean z16) {
        m2.j("LiteAppAlbumAdapter", "LivePhotoSelectCallback onClickChangeSelect:%b", Boolean.valueOf(z16));
        n nVar = this.f275299c;
        ArrayList arrayList = nVar.f275323g;
        GalleryItem$MediaItem galleryItem$MediaItem = this.f275297a;
        boolean zContains = arrayList.contains(galleryItem$MediaItem);
        int i16 = this.f275298b;
        if (!zContains) {
            m2.j("LiteAppAlbumAdapter", "no select but live icon state changed! position:%d", Integer.valueOf(i16));
            return;
        }
        int iIndexOf = nVar.f275323g.indexOf(galleryItem$MediaItem);
        j jVar = nVar.f275324h;
        if (jVar != null) {
            ((p) jVar).m(nVar.y(), i16, iIndexOf, 0);
        }
    }
}

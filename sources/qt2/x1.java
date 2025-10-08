package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;

/* loaded from: classes10.dex */
public class x1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f340080d;

    /* renamed from: e */
    public final /* synthetic */ int f340081e;

    /* renamed from: f */
    public final /* synthetic */ y1 f340082f;

    public x1(y1 y1Var, int i16, int i17) {
        this.f340082f = y1Var;
        this.f340080d = i16;
        this.f340081e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        ft2.m1 m1Var;
        GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) this.f340082f.f340095d.get();
        if (galleryItem$AlbumItem == null || (m1Var = ft2.p0.j().f233542e) == null || ((ft2.f) m1Var).f233400g || !galleryItem$AlbumItem.f130036o) {
            return;
        }
        galleryItem$AlbumItem.f130030f = this.f340080d;
        galleryItem$AlbumItem.f130032h = this.f340081e;
        galleryItem$AlbumItem.f130036o = false;
        this.f340082f.f340096e.notifyDataSetChanged();
    }
}

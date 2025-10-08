package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes10.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f340095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2 f340096e;

    public y1(a2 a2Var, AtomicReference atomicReference) {
        this.f340096e = a2Var;
        this.f340095d = atomicReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) this.f340095d.get();
        if (galleryItem$AlbumItem == null) {
            return;
        }
        ft2.m1 m1Var = ft2.p0.j().f233542e;
        if (!galleryItem$AlbumItem.f130036o || m1Var == null || ((ft2.f) m1Var).f233400g) {
            return;
        }
        try {
            System.currentTimeMillis();
            int i16 = galleryItem$AlbumItem.f130032h;
            ft2.p0.m().c(new x1(this, galleryItem$AlbumItem.f130030f, i16));
            System.currentTimeMillis();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GalleryAdapter", th6, "counting album size fail", new Object[0]);
        }
    }
}

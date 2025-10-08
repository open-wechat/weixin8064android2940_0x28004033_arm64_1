package xq0;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;

/* loaded from: classes6.dex */
public final class m1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o1 f426544d;

    /* renamed from: e */
    public final /* synthetic */ GalleryItem$MediaItem f426545e;

    public m1(o1 o1Var, GalleryItem$MediaItem galleryItem$MediaItem) {
        this.f426544d = o1Var;
        this.f426545e = galleryItem$MediaItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f426544d.c(this.f426545e);
    }
}

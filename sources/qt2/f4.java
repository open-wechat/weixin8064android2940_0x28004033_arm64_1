package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes10.dex */
public class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f339809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339810e;

    public f4(ImagePreviewUI imagePreviewUI, GalleryItem$MediaItem galleryItem$MediaItem) {
        this.f339810e = imagePreviewUI;
        this.f339809d = galleryItem$MediaItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ImagePreviewUI.S1;
        this.f339810e.o7(this.f339809d);
    }
}

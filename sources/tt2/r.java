package tt2;

import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;

/* loaded from: classes7.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TouchableGalleryScrollBar f366993d;

    public r(TouchableGalleryScrollBar touchableGalleryScrollBar) {
        this.f366993d = touchableGalleryScrollBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f366993d.f130279v = false;
    }
}

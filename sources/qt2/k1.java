package qt2;

import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l1 f339888d;

    public k1(l1 l1Var) {
        this.f339888d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlbumPreviewUI albumPreviewUI;
        WeakReference weakReference = this.f339888d.f339918d;
        if (weakReference == null || (albumPreviewUI = (AlbumPreviewUI) weakReference.get()) == null) {
            return;
        }
        albumPreviewUI.setSmartGalleryEntryVisibility(true);
        albumPreviewUI.T1 = true;
    }
}

package qt2;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;

/* loaded from: classes10.dex */
public class y2 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageFolderMgrView f340097d;

    public y2(ImageFolderMgrView imageFolderMgrView) {
        this.f340097d = imageFolderMgrView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ImageFolderMgrView imageFolderMgrView = this.f340097d;
        if (imageFolderMgrView.f130171q == null && imageFolderMgrView.f130170p.size() <= 0) {
            return true;
        }
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(imageFolderMgrView.f130170p.size());
        objArr[1] = Boolean.valueOf(imageFolderMgrView.f130171q != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageFolderMgrView", "onPreDraw pAlbums size=%d, had favoriteAlbum=%s", objArr);
        ft2.p0.m().c(new x2(this));
        return false;
    }
}

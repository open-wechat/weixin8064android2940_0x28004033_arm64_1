package qt2;

import android.view.MenuItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;

/* loaded from: classes10.dex */
public class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339887d;

    public k0(AlbumPreviewUI albumPreviewUI) {
        this.f339887d = albumPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "backBtn", null);
        AlbumPreviewUI albumPreviewUI = this.f339887d;
        albumPreviewUI.m7();
        albumPreviewUI.v7(-2, albumPreviewUI.getIntent().putExtra("send_raw_img", albumPreviewUI.D));
        ImageFolderMgrView imageFolderMgrView = albumPreviewUI.f130137r;
        if (imageFolderMgrView == null || !imageFolderMgrView.f130167m) {
            albumPreviewUI.getClass();
            albumPreviewUI.finish();
            return true;
        }
        imageFolderMgrView.d();
        albumPreviewUI.playActionBarOperationAreaAnim();
        return true;
    }
}

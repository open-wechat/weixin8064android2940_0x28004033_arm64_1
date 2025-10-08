package qt2;

import android.view.MenuItem;
import com.tencent.mm.plugin.gallery.ui.SelectAlbumPreviewFolderUI;

/* loaded from: classes10.dex */
public class c5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectAlbumPreviewFolderUI f339773d;

    public c5(SelectAlbumPreviewFolderUI selectAlbumPreviewFolderUI) {
        this.f339773d = selectAlbumPreviewFolderUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f339773d.finish();
        return false;
    }
}

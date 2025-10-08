package iy3;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumUI f275147d;

    public s(SnsAlbumUI snsAlbumUI) {
        this.f275147d = snsAlbumUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$2");
        SnsAlbumUI snsAlbumUI = this.f275147d;
        if (snsAlbumUI.getActivity() != null) {
            snsAlbumUI.getActivity().finish();
        }
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$2");
        return true;
    }
}

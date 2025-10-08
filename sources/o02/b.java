package o02;

import android.view.MenuItem;
import com.tencent.mm.plugin.fav.offline.ui.FavOfflineWebViewUI;

/* loaded from: classes6.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavOfflineWebViewUI f315857d;

    public b(FavOfflineWebViewUI favOfflineWebViewUI) {
        this.f315857d = favOfflineWebViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f315857d.finish();
        return true;
    }
}

package rv2;

import android.view.MenuItem;
import com.tencent.mm.plugin.game.media.GameTabGalleryUI;

/* loaded from: classes3.dex */
public class j2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameTabGalleryUI f349858d;

    public j2(GameTabGalleryUI gameTabGalleryUI) {
        this.f349858d = gameTabGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f349858d.finish();
        return false;
    }
}

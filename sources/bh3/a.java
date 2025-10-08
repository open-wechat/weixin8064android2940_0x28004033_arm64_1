package bh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;

/* loaded from: classes6.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AttachDownloadPage f15937d;

    public a(AttachDownloadPage attachDownloadPage) {
        this.f15937d = attachDownloadPage;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f15937d.finish();
        return true;
    }
}

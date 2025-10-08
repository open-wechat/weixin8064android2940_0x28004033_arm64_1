package bh3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;

/* loaded from: classes6.dex */
public class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AttachDownloadPage f15952d;

    public c(AttachDownloadPage attachDownloadPage) {
        this.f15952d = attachDownloadPage;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        AttachDownloadPage attachDownloadPage = this.f15952d;
        tw4.e1.h(attachDownloadPage, "", new String[]{attachDownloadPage.getString(R.string.hjg)}, "", false, new b(this));
        return true;
    }
}

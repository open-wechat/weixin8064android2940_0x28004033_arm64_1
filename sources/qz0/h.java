package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;

/* loaded from: classes6.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindGoogleContactUI f341034d;

    public h(BindGoogleContactUI bindGoogleContactUI) {
        this.f341034d = bindGoogleContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f341034d.finish();
        return true;
    }
}

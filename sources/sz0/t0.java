package sz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.friend.ui.RecoverAccountUI1;

/* loaded from: classes7.dex */
public class t0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecoverAccountUI1 f359773d;

    public t0(RecoverAccountUI1 recoverAccountUI1) {
        this.f359773d = recoverAccountUI1;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f359773d.finish();
        return true;
    }
}

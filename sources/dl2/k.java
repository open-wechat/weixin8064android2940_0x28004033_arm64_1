package dl2;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import pp2.f5;
import pp2.xa;
import tw4.t4;
import wq4.u92;

/* loaded from: classes.dex */
public final class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f214845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa f214846e;

    public k(FinderItem finderItem, xa xaVar) {
        this.f214845d = finderItem;
        this.f214846e = xaVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            ((f5) n0.c(f5.class)).getClass();
            k32.z zVar = k32.z.f286074e;
            FinderItem finderItem = this.f214845d;
            zVar.t(finderItem.getId(), finderItem.getFeedObject(), finderItem.getObjectNonceId(), u92.OpenComment, this.f214846e);
        }
    }
}

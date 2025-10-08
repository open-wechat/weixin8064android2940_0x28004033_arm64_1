package tf3;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes7.dex */
public class v implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f364283d;

    public v(a0 a0Var) {
        this.f364283d = a0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int itemId = menuItem.getItemId();
        m2.j("MicroMsg.ProfileMenuManager", "onMMMenuItemSelected() called with: menuItemId = [" + itemId + "], index = [" + i16 + "]", null);
        a0 a0Var = this.f364283d;
        if (itemId == 11) {
            a0Var.g(false);
        } else if (itemId == 12) {
            a0Var.g(true);
        }
    }
}

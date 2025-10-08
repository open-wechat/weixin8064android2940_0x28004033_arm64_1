package gf2;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes2.dex */
public final class c implements t4 {

    /* renamed from: d */
    public final /* synthetic */ e f237975d;

    public c(e eVar) {
        this.f237975d = eVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        e eVar = this.f237975d;
        if (itemId == 20002) {
            eVar.getClass();
            eVar.p();
            return;
        }
        if (itemId == 20003) {
            eVar.getClass();
            eVar.getClass();
        } else if (itemId == 20005) {
            eVar.f();
        } else if (itemId == 20008) {
            eVar.y();
        } else {
            if (itemId != 20009) {
                return;
            }
            eVar.z();
        }
    }
}

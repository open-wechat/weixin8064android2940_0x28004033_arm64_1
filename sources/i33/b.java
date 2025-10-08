package i33;

import android.view.MenuItem;
import java.util.HashMap;
import tw4.t4;

/* loaded from: classes.dex */
public final class b implements t4 {

    /* renamed from: d */
    public final /* synthetic */ e f266602d;

    public b(e eVar) {
        this.f266602d = eVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        HashMap map = new HashMap();
        map.put("idx", Integer.valueOf(menuItem.getItemId()));
        e eVar = this.f266602d;
        eVar.r().invoke(eVar.l(map));
    }
}

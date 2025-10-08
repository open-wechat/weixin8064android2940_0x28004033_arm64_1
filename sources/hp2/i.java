package hp2;

import android.view.MenuItem;
import java.util.Iterator;
import java.util.List;
import tw4.t4;

/* loaded from: classes6.dex */
public final class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f264184d;

    public i(List list) {
        this.f264184d = list;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Object next;
        di5.a aVar;
        Iterator it = this.f264184d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            f fVar = (f) next;
            boolean z16 = false;
            if (menuItem != null && fVar.f264172a == menuItem.getItemId()) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        f fVar2 = (f) next;
        if (fVar2 == null || (aVar = fVar2.f264175d) == null) {
            return;
        }
        aVar.invoke();
    }
}

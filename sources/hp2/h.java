package hp2;

import android.view.MenuItem;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import tw4.r4;

/* loaded from: classes6.dex */
public final class h implements r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f264181a;

    public h(List list) {
        this.f264181a = list;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        Object next;
        di5.q qVar;
        Iterator it = this.f264181a.iterator();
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
        if (fVar2 == null || (qVar = fVar2.f264176e) == null) {
            return;
        }
        qVar.invoke(view, Integer.valueOf(i16), menuItem);
    }
}

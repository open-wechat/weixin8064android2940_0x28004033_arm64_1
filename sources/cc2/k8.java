package cc2;

import android.view.MenuItem;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class k8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f22390d;

    public k8(l8 l8Var) {
        this.f22390d = l8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Object next;
        l8 l8Var = this.f22390d;
        Iterator it = l8Var.f22426f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dc2.g) next).u() == menuItem.getItemId()) {
                    break;
                }
            }
        }
        dc2.g gVar = (dc2.g) next;
        if (gVar != null) {
            gVar.w();
        }
        i6 i6Var = l8Var.f22424d;
        if (i6Var != null) {
            i6Var.c();
        }
    }
}

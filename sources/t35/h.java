package t35;

import android.view.MenuItem;
import nt0.s1;
import tw4.t4;

/* loaded from: classes7.dex */
public final class h implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f360677d;

    public h(i iVar) {
        this.f360677d = iVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            s1.E(this.f360677d.f360678e.v());
        }
    }
}

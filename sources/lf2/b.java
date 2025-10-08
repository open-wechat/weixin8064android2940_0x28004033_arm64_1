package lf2;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes2.dex */
public final class b implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f298041d;

    public b(int i16, di5.a aVar) {
        this.f298041d = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            this.f298041d.invoke();
        }
    }
}

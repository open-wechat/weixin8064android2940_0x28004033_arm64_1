package ko2;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes3.dex */
public final class r implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f292688d;

    public r(di5.a aVar) {
        this.f292688d = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 4) {
            this.f292688d.invoke();
        }
    }
}

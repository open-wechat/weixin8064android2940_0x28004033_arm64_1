package p62;

import android.view.MenuItem;
import wq4.rv1;

/* loaded from: classes.dex */
public final class eb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f324736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f324737e;

    public eb(rv1 rv1Var, di5.a aVar) {
        this.f324736d = rv1Var;
        this.f324737e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 4) {
            this.f324736d.set(1, 1);
            this.f324737e.invoke();
        }
    }
}

package t35;

import android.view.MenuItem;
import android.widget.RelativeLayout;
import tw4.t4;

/* loaded from: classes.dex */
public final class o implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f360702d;

    public o(RelativeLayout relativeLayout) {
        this.f360702d = relativeLayout;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            this.f360702d.performClick();
        }
    }
}

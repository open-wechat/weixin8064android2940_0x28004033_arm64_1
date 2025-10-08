package l0;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class x extends f implements MenuItem.OnActionExpandListener {

    /* renamed from: e */
    public final /* synthetic */ z f294992e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        super(onActionExpandListener);
        this.f294992e = zVar;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return ((MenuItem.OnActionExpandListener) this.f294880d).onMenuItemActionCollapse(this.f294992e.c(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem) {
        return ((MenuItem.OnActionExpandListener) this.f294880d).onMenuItemActionExpand(this.f294992e.c(menuItem));
    }
}
